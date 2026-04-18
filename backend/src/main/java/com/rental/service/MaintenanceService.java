package com.rental.service;

import com.rental.entity.*;
import com.rental.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceService {

    private final MaintenanceRequestRepository maintenanceRepository;
    private final PropertyRepository propertyRepository;
    private final TenantRepository tenantRepository;

    public List<MaintenanceRequest> getByProperty(Long propertyId) {
        return maintenanceRepository.findByPropertyId(propertyId);
    }

    public List<MaintenanceRequest> getByTenant(Long tenantId) {
        return maintenanceRepository.findByTenantId(tenantId);
    }

    @Transactional
    public MaintenanceRequest submit(Long propertyId, Long tenantId, String title,
                                     String description, String category, String priority) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found"));
        Tenant tenant = tenantId != null ? tenantRepository.findById(tenantId).orElse(null) : null;

        return maintenanceRepository.save(MaintenanceRequest.builder()
                .property(property).tenant(tenant).title(title).description(description)
                .category(MaintenanceRequest.Category.valueOf(category))
                .priority(MaintenanceRequest.Priority.valueOf(priority))
                .status(MaintenanceRequest.MaintenanceStatus.OPEN)
                .build());
    }

    @Transactional
    public MaintenanceRequest updateStatus(Long id, String status, String assignedTo,
                                            BigDecimal actualCost) {
        MaintenanceRequest req = maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        req.setStatus(MaintenanceRequest.MaintenanceStatus.valueOf(status));
        if (assignedTo != null) req.setAssignedTo(assignedTo);
        if (actualCost != null) req.setActualCost(actualCost);
        if ("RESOLVED".equals(status)) req.setResolvedAt(LocalDateTime.now());
        return maintenanceRepository.save(req);
    }
}
