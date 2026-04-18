package com.rental.repository;

import com.rental.entity.MaintenanceRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface MaintenanceRequestRepository extends JpaRepository<MaintenanceRequest, Long> {
    List<MaintenanceRequest> findByPropertyId(Long propertyId);
    List<MaintenanceRequest> findByTenantId(Long tenantId);
    List<MaintenanceRequest> findByStatus(MaintenanceRequest.MaintenanceStatus status);

    @Query("SELECT m FROM MaintenanceRequest m WHERE m.property.id = :propertyId AND m.status != 'RESOLVED'")
    List<MaintenanceRequest> findOpenByProperty(Long propertyId);
}
