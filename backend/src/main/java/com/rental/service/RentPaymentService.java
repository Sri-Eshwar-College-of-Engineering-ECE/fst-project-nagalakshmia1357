package com.rental.service;

import com.rental.entity.*;
import com.rental.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RentPaymentService {

    private final RentPaymentRepository paymentRepository;
    private final LeaseRepository leaseRepository;

    public List<RentPayment> getPaymentsByLease(Long leaseId) {
        return paymentRepository.findByLeaseId(leaseId);
    }

    public List<RentPayment> getOverduePayments() {
        return paymentRepository.findOverduePayments(LocalDate.now());
    }

    @Transactional
    public RentPayment recordPayment(Long leaseId, BigDecimal amountPaid,
                                     LocalDate paidDate, RentPayment.PaymentMethod method,
                                     String transactionRef, String notes) {
        Lease lease = leaseRepository.findById(leaseId)
                .orElseThrow(() -> new RuntimeException("Lease not found: " + leaseId));

        LocalDate dueDate = LocalDate.now().withDayOfMonth(lease.getRentDueDay());
        BigDecimal lateFee = calculateLateFee(amountPaid, paidDate, dueDate, lease.getLateFeePercent());

        RentPayment.PaymentStatus status = amountPaid.compareTo(lease.getMonthlyRent()) >= 0
                ? RentPayment.PaymentStatus.PAID : RentPayment.PaymentStatus.PARTIAL;

        RentPayment payment = RentPayment.builder()
                .lease(lease)
                .amountDue(lease.getMonthlyRent())
                .amountPaid(amountPaid)
                .lateFee(lateFee)
                .dueDate(dueDate)
                .paidDate(paidDate != null ? paidDate : LocalDate.now())
                .paymentMethod(method)
                .transactionRef(transactionRef)
                .status(status)
                .notes(notes)
                .build();
        return paymentRepository.save(payment);
    }

    private BigDecimal calculateLateFee(BigDecimal amount, LocalDate paidDate,
                                         LocalDate dueDate, BigDecimal lateFeePercent) {
        if (paidDate != null && paidDate.isAfter(dueDate)) {
            return amount.multiply(lateFeePercent).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO;
    }

    @Transactional
    public void markOverduePayments() {
        List<RentPayment> overdue = paymentRepository.findOverduePayments(LocalDate.now());
        overdue.forEach(p -> p.setStatus(RentPayment.PaymentStatus.OVERDUE));
        paymentRepository.saveAll(overdue);
    }
}
