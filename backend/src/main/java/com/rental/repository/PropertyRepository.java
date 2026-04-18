package com.rental.repository;

import com.rental.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface PropertyRepository extends JpaRepository<Property, Long> {
    List<Property> findByOwnerId(Long ownerId);
    List<Property> findByStatus(Property.PropertyStatus status);
    List<Property> findByCityIgnoreCase(String city);

    @Query("SELECT p FROM Property p WHERE p.owner.id = :ownerId AND p.status = :status")
    List<Property> findByOwnerIdAndStatus(Long ownerId, Property.PropertyStatus status);
}
