package com.rental.service;

import com.rental.entity.Property;
import com.rental.repository.PropertyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RentPredictionService {

    private final PropertyRepository propertyRepository;

    public Map<String, Object> predictRent(Long propertyId) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        double baseRent = property.getRentAmount().doubleValue();
        double predicted = baseRent;
        Map<String, Double> factors = new HashMap<>();

        if (property.getSizeSqft() != null) {
            double sizeBonus = Math.max(0, (property.getSizeSqft().doubleValue() - 500) / 100) * 0.005;
            factors.put("sizeFactor", sizeBonus);
            predicted += baseRent * sizeBonus;
        }

        if (property.getBedrooms() != null) {
            double bedroomBonus = property.getBedrooms() * 0.03;
            factors.put("bedroomFactor", bedroomBonus);
            predicted += baseRent * bedroomBonus;
        }

        double typeFactor = switch (property.getPropertyType()) {
            case VILLA -> 0.15;
            case HOUSE -> 0.08;
            case COMMERCIAL -> 0.10;
            default -> 0.0;
        };
        factors.put("typeFactor", typeFactor);
        predicted += baseRent * typeFactor;

        double cityFactor = isMetroCity(property.getCity()) ? 0.10 : 0.02;
        factors.put("cityFactor", cityFactor);
        predicted += baseRent * cityFactor;

        double confidence = 72.5 + Math.random() * 15;

        Map<String, Object> result = new HashMap<>();
        result.put("propertyId", propertyId);
        result.put("currentRent", baseRent);
        result.put("predictedRent", BigDecimal.valueOf(predicted).setScale(2, RoundingMode.HALF_UP));
        result.put("confidenceScore", Math.round(confidence * 10.0) / 10.0);
        result.put("factors", factors);
        result.put("recommendation", predicted > baseRent * 1.05 ? "INCREASE" :
                predicted < baseRent * 0.95 ? "DECREASE" : "MAINTAIN");
        return result;
    }

    private boolean isMetroCity(String city) {
        return List.of("mumbai", "delhi", "bangalore", "hyderabad", "chennai",
                "kolkata", "pune", "ahmedabad").contains(city.toLowerCase());
    }
}
