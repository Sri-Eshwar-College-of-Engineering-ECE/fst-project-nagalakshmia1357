package com.rental.controller;

import com.rental.entity.Lease;
import com.rental.service.LeaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/leases")
@RequiredArgsConstructor
public class LeaseController {

    private final LeaseService leaseService;

    @GetMapping
    public ResponseEntity<List<Lease>> getAll() {
        return ResponseEntity.ok(leaseService.getAll());
    }

    @GetMapping("/tenant/{tenantId}")
    public ResponseEntity<List<Lease>> getByTenant(@PathVariable Long tenantId) {
        return ResponseEntity.ok(leaseService.getByTenant(tenantId));
    }

    @GetMapping("/property/{propertyId}")
    public ResponseEntity<List<Lease>> getByProperty(@PathVariable Long propertyId) {
        return ResponseEntity.ok(leaseService.getByProperty(propertyId));
    }

    @PostMapping
    public ResponseEntity<Lease> create(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(leaseService.create(
                Long.valueOf(body.get("propertyId").toString()),
                Long.valueOf(body.get("tenantId").toString()),
                LocalDate.parse(body.get("startDate").toString()),
                LocalDate.parse(body.get("endDate").toString()),
                new BigDecimal(body.get("monthlyRent").toString()),
                body.get("securityDeposit") != null ? new BigDecimal(body.get("securityDeposit").toString()) : null,
                body.get("rentDueDay") != null ? Integer.valueOf(body.get("rentDueDay").toString()) : null,
                body.get("lateFeePercent") != null ? new BigDecimal(body.get("lateFeePercent").toString()) : null
        ));
    }

    @PutMapping("/{id}/terminate")
    public ResponseEntity<Lease> terminate(@PathVariable Long id) {
        return ResponseEntity.ok(leaseService.terminate(id));
    }
}
