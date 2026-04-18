package com.rental.service;

import com.rental.entity.*;
import com.rental.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaseService {

    private final LeaseRepository leaseRepository;
    private final PropertyRepository propertyRepository;
    private final TenantRepository tenantRepository;

    public List<Lease> getAll() { return leaseRepository.findAll(); }

    public List<Lease> getByTenant(Long tenantId) { return leaseRepository.findByTenantId(tenantId); }

    public List<Lease> getByProperty(Long propertyId) { return leaseRepository.findByPropertyId(propertyId); }

    @Transactional
    public Lease create(Long propertyId, Long tenantId, LocalDate start, LocalDate end,
                        BigDecimal rent, BigDecimal deposit, Integer dueDay, BigDecimal lateFee) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found"));
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        Lease lease = Lease.builder()
                .property(property).tenant(tenant)
                .startDate(start).endDate(end)
                .monthlyRent(rent).securityDeposit(deposit)
                .rentDueDay(dueDay != null ? dueDay : 1)
                .lateFeePercent(lateFee != null ? lateFee : new BigDecimal("5.00"))
                .status(Lease.LeaseStatus.ACTIVE)
                .build();

        property.setStatus(Property.PropertyStatus.OCCUPIED);
        propertyRepository.save(property);
        return leaseRepository.save(lease);
    }

    @Transactional
    public Lease terminate(Long leaseId) {
        Lease lease = leaseRepository.findById(leaseId)
                .orElseThrow(() -> new RuntimeException("Lease not found"));
        lease.setStatus(Lease.LeaseStatus.TERMINATED);
        lease.getProperty().setStatus(Property.PropertyStatus.AVAILABLE);
        propertyRepository.save(lease.getProperty());
        return leaseRepository.save(lease);
    }
}
