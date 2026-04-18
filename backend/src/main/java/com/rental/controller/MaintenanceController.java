package com.rental.controller;

import com.rental.entity.MaintenanceRequest;
import com.rental.service.MaintenanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/maintenance")
@RequiredArgsConstructor
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    @GetMapping("/property/{propertyId}")
    public ResponseEntity<List<MaintenanceRequest>> getByProperty(@PathVariable Long propertyId) {
        return ResponseEntity.ok(maintenanceService.getByProperty(propertyId));
    }

    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<MaintenanceRequest>> getByTenant(@PathVariable Long tenantId) {
        return ResponseEntity.ok(maintenanceService.getByTenant(tenantId));
    }

    @PostMapping
    public ResponseEntity<MaintenanceRequest> submit(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(maintenanceService.submit(
                Long.valueOf(body.get("propertyId").toString()),
                body.get("tenantId") != null ? Long.valueOf(body.get("tenantId").toString()) : null,
                body.get("title").toString(),
                body.getOrDefault("description", "").toString(),
                body.get("category").toString(),
                body.getOrDefault("priority", "MEDIUM").toString()
        ));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<MaintenanceRequest> updateStatus(@PathVariable Long id,
                                                            @RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(maintenanceService.updateStatus(
                id,
                body.get("status").toString(),
                body.getOrDefault("assignedTo", null) != null ? body.get("assignedTo").toString() : null,
                body.get("actualCost") != null ? new BigDecimal(body.get("actualCost").toString()) : null
        ));
    }
}
