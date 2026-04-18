package com.rental.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "properties")
public class Property {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "owner_id", nullable = false) private User owner;
    @Column(nullable = false) private String title;
    @Column(nullable = false) private String address;
    @Column(nullable = false) private String city;
    private String state, zipCode, description, imageUrl;
    @Enumerated(EnumType.STRING) @Column(name = "property_type", nullable = false) private PropertyType propertyType;
    private BigDecimal sizeSqft, rentAmount, depositAmount;
    private Integer bedrooms, bathrooms;
    @Enumerated(EnumType.STRING) private PropertyStatus status = PropertyStatus.AVAILABLE;
    @Column(name = "created_at") private LocalDateTime createdAt = LocalDateTime.now();
    @Column(name = "updated_at") private LocalDateTime updatedAt = LocalDateTime.now();

    @PreUpdate public void preUpdate() { this.updatedAt = LocalDateTime.now(); }

    public Property() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getOwner() { return owner; }
    public void setOwner(User owner) { this.owner = owner; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getZipCode() { return zipCode; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }
    public PropertyType getPropertyType() { return propertyType; }
    public void setPropertyType(PropertyType propertyType) { this.propertyType = propertyType; }
    public BigDecimal getSizeSqft() { return sizeSqft; }
    public void setSizeSqft(BigDecimal sizeSqft) { this.sizeSqft = sizeSqft; }
    public Integer getBedrooms() { return bedrooms; }
    public void setBedrooms(Integer bedrooms) { this.bedrooms = bedrooms; }
    public Integer getBathrooms() { return bathrooms; }
    public void setBathrooms(Integer bathrooms) { this.bathrooms = bathrooms; }
    public BigDecimal getRentAmount() { return rentAmount; }
    public void setRentAmount(BigDecimal rentAmount) { this.rentAmount = rentAmount; }
    public BigDecimal getDepositAmount() { return depositAmount; }
    public void setDepositAmount(BigDecimal depositAmount) { this.depositAmount = depositAmount; }
    public PropertyStatus getStatus() { return status; }
    public void setStatus(PropertyStatus status) { this.status = status; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final Property p = new Property();
        public Builder owner(User v) { p.owner = v; return this; }
        public Builder title(String v) { p.title = v; return this; }
        public Builder address(String v) { p.address = v; return this; }
        public Builder city(String v) { p.city = v; return this; }
        public Builder state(String v) { p.state = v; return this; }
        public Builder zipCode(String v) { p.zipCode = v; return this; }
        public Builder propertyType(PropertyType v) { p.propertyType = v; return this; }
        public Builder sizeSqft(BigDecimal v) { p.sizeSqft = v; return this; }
        public Builder bedrooms(Integer v) { p.bedrooms = v; return this; }
        public Builder bathrooms(Integer v) { p.bathrooms = v; return this; }
        public Builder rentAmount(BigDecimal v) { p.rentAmount = v; return this; }
        public Builder depositAmount(BigDecimal v) { p.depositAmount = v; return this; }
        public Builder description(String v) { p.description = v; return this; }
        public Builder status(PropertyStatus v) { p.status = v; return this; }
        public Property build() { return p; }
    }

    public enum PropertyType  { APARTMENT, HOUSE, COMMERCIAL, VILLA }
    public enum PropertyStatus { AVAILABLE, OCCUPIED, MAINTENANCE, INACTIVE }
}
