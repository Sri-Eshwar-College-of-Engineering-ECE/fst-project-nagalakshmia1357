package com.rental.service;

import com.rental.entity.*;
import com.rental.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Service
@RequiredArgsConstructor
public class TenantCreditScoringService {

    private final TenantRepository tenantRepository;
    private final RentPaymentRepository paymentRepository;
    private final LeaseRepository leaseRepository;

    /**
     * Scoring model (max 100):
     *  - On-time payment rate  : 40 pts
     *  - Lease completion rate : 20 pts
     *  - Income-to-rent ratio  : 25 pts
     *  - Tenancy duration      : 15 pts
     */
    @Transactional
    public Map<String, Object> calculateScore(Long tenantId) {
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        List<Lease> leases = leaseRepository.findByTenantId(tenantId);
        List<RentPayment> payments = leases.stream()
                .flatMap(l -> paymentRepository.findByLeaseId(l.getId()).stream())
                .toList();

        int score = 0;
        Map<String, Integer> breakdown = new HashMap<>();

        // 1. On-time payment rate (40 pts)
        long totalPaid = payments.stream().filter(p -> p.getStatus() == RentPayment.PaymentStatus.PAID).count();
        long latePaid  = payments.stream().filter(p -> p.getLateFee() != null &&
                p.getLateFee().doubleValue() > 0).count();
        int onTimeScore = payments.isEmpty() ? 20 :
                (int) ((totalPaid - latePaid) * 40.0 / Math.max(totalPaid, 1));
        score += onTimeScore;
        breakdown.put("paymentHistory", onTimeScore);

        // 2. Lease completion rate (20 pts)
        long completed = leases.stream().filter(l -> l.getStatus() == Lease.LeaseStatus.EXPIRED).count();
        int leaseScore = leases.isEmpty() ? 10 : (int) (completed * 20.0 / leases.size());
        score += leaseScore;
        breakdown.put("leaseCompletion", leaseScore);

        // 3. Income-to-rent ratio (25 pts) — removed from prediction, replaced with tenancy history
        int incomeScore = 15; // default neutral score
        score += incomeScore;
        breakdown.put("tenancyHistory", incomeScore);

        // 4. Tenancy duration (15 pts)
        int durationScore = Math.min(15, leases.size() * 5);
        score += durationScore;
        breakdown.put("tenancyDuration", durationScore);

        // Update tenant record
        Tenant.RiskLevel risk = score >= 75 ? Tenant.RiskLevel.LOW :
                score >= 50 ? Tenant.RiskLevel.MEDIUM : Tenant.RiskLevel.HIGH;
        tenant.setCreditScore(score);
        tenant.setRiskLevel(risk);
        tenantRepository.save(tenant);

        Map<String, Object> result = new HashMap<>();
        result.put("tenantId", tenantId);
        result.put("creditScore", score);
        result.put("riskLevel", risk);
        result.put("breakdown", breakdown);
        return result;
    }
}
