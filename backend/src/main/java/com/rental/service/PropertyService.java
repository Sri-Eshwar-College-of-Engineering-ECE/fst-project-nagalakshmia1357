package com.rental.service;

import com.rental.entity.*;
import com.rental.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final UserRepository userRepository;

    public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }

    public List<Property> getPropertiesByOwner(Long ownerId) {
        return propertyRepository.findByOwnerId(ownerId);
    }

    public Property getById(Long id) {
        return propertyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Property not found: " + id));
    }

    @Transactional
    public Property create(Long ownerId, String title, String address, String city,
                           String state, String zipCode, String type,
                           BigDecimal size, Integer beds, Integer baths,
                           BigDecimal rent, BigDecimal deposit, String description) {
        User owner = userRepository.findById(ownerId)
                .orElseThrow(() -> new RuntimeException("Owner not found"));
        Property p = Property.builder()
                .owner(owner).title(title).address(address).city(city)
                .state(state).zipCode(zipCode)
                .propertyType(Property.PropertyType.valueOf(type))
                .sizeSqft(size).bedrooms(beds).bathrooms(baths)
                .rentAmount(rent).depositAmount(deposit).description(description)
                .status(Property.PropertyStatus.AVAILABLE)
                .build();
        return propertyRepository.save(p);
    }

    @Transactional
    public Property updateStatus(Long id, Property.PropertyStatus status) {
        Property p = getById(id);
        p.setStatus(status);
        return propertyRepository.save(p);
    }

    @Transactional
    public void delete(Long id) {
        propertyRepository.deleteById(id);
    }
}
