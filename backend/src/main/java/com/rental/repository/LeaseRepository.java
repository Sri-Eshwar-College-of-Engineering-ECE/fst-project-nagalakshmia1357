package com.rental.repository;

import com.rental.entity.Lease;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LeaseRepository extends JpaRepository<Lease, Long> {
    List<Lease> findByTenantId(Long tenantId);
    List<Lease> findByPropertyId(Long propertyId);
    Optional<Lease> findByPropertyIdAndStatus(Long propertyId, Lease.LeaseStatus status);

    @Query("SELECT l FROM Lease l WHERE l.endDate BETWEEN :today AND :futureDate AND l.status = 'ACTIVE'")
    List<Lease> findExpiringLeases(LocalDate today, LocalDate futureDate);
}
