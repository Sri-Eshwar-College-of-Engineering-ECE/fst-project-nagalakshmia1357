package com.rental.controller;

import com.rental.entity.Property;
import com.rental.service.PropertyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/properties")
@RequiredArgsConstructor
public class PropertyController {

    private final PropertyService propertyService;

    @GetMapping
    public ResponseEntity<List<Property>> getAll() {
        return ResponseEntity.ok(propertyService.getAllProperties());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Property> getById(@PathVariable Long id) {
        return ResponseEntity.ok(propertyService.getById(id));
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Property>> getByOwner(@PathVariable Long ownerId) {
        return ResponseEntity.ok(propertyService.getPropertiesByOwner(ownerId));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('OWNER','MANAGER')")
    public ResponseEntity<Property> create(@RequestBody Map<String, Object> body) {
        Property p = propertyService.create(
                Long.valueOf(body.get("ownerId").toString()),
                body.get("title").toString(),
                body.get("address").toString(),
                body.get("city").toString(),
                body.getOrDefault("state", "").toString(),
                body.getOrDefault("zipCode", "").toString(),
                body.get("propertyType").toString(),
                body.get("sizeSqft") != null ? new BigDecimal(body.get("sizeSqft").toString()) : null,
                body.get("bedrooms") != null ? Integer.valueOf(body.get("bedrooms").toString()) : null,
                body.get("bathrooms") != null ? Integer.valueOf(body.get("bathrooms").toString()) : null,
                new BigDecimal(body.get("rentAmount").toString()),
                body.get("depositAmount") != null ? new BigDecimal(body.get("depositAmount").toString()) : null,
                body.getOrDefault("description", "").toString()
        );
        return ResponseEntity.ok(p);
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('OWNER','MANAGER')")
    public ResponseEntity<Property> updateStatus(@PathVariable Long id,
                                                  @RequestParam String status) {
        return ResponseEntity.ok(propertyService.updateStatus(id, Property.PropertyStatus.valueOf(status)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        propertyService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
