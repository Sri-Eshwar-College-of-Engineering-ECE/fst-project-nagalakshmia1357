package com.rental.controller;

import com.rental.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;
    private final RentPredictionService predictionService;
    private final TenantCreditScoringService creditScoringService;

    @GetMapping("/dashboard/{ownerId}")
    public ResponseEntity<Map<String, Object>> getDashboard(@PathVariable Long ownerId) {
        return ResponseEntity.ok(analyticsService.getDashboardSummary(ownerId));
    }

    @GetMapping("/roi/{propertyId}")
    public ResponseEntity<Map<String, Object>> getRoi(@PathVariable Long propertyId) {
        return ResponseEntity.ok(analyticsService.getRoiAnalysis(propertyId));
    }

    @GetMapping("/predict-rent/{propertyId}")
    public ResponseEntity<Map<String, Object>> predictRent(@PathVariable Long propertyId) {
        return ResponseEntity.ok(predictionService.predictRent(propertyId));
    }

    @GetMapping("/credit-score/{tenantId}")
    public ResponseEntity<Map<String, Object>> getCreditScore(@PathVariable Long tenantId) {
        return ResponseEntity.ok(creditScoringService.calculateScore(tenantId));
    }
}
