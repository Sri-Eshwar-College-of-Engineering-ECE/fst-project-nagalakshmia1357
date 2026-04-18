package com.rental.repository;

import com.rental.entity.RentPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface RentPaymentRepository extends JpaRepository<RentPayment, Long> {
    List<RentPayment> findByLeaseId(Long leaseId);
    List<RentPayment> findByStatus(RentPayment.PaymentStatus status);

    @Query("SELECT rp FROM RentPayment rp WHERE rp.dueDate <= :date AND rp.status = 'PENDING'")
    List<RentPayment> findOverduePayments(LocalDate date);

    @Query("SELECT rp FROM RentPayment rp WHERE rp.dueDate BETWEEN :start AND :end")
    List<RentPayment> findPaymentsDueBetween(LocalDate start, LocalDate end);

    @Query("SELECT SUM(rp.amountPaid) FROM RentPayment rp WHERE rp.lease.property.id = :propertyId AND rp.status = 'PAID'")
    Double getTotalCollectedByProperty(Long propertyId);
}
