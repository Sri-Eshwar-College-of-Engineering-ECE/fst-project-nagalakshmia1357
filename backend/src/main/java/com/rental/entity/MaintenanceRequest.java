package com.rental.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "maintenance_requests")
public class MaintenanceRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "property_id", nullable = false) private Property property;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "tenant_id") private Tenant tenant;
    @Column(nullable = false) private String title;
    private String description, assignedTo, imageUrl;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private Category category;
    @Enumerated(EnumType.STRING) private Priority priority = Priority.MEDIUM;
    @Enumerated(EnumType.STRING) private MaintenanceStatus status = MaintenanceStatus.OPEN;
    private BigDecimal estimatedCost, actualCost;
    @Column(name = "opened_at") private LocalDateTime openedAt = LocalDateTime.now();
    @Column(name = "resolved_at") private LocalDateTime resolvedAt;

    public MaintenanceRequest() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Property getProperty() { return property; }
    public void setProperty(Property property) { this.property = property; }
    public Tenant getTenant() { return tenant; }
    public void setTenant(Tenant tenant) { this.tenant = tenant; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }
    public MaintenanceStatus getStatus() { return status; }
    public void setStatus(MaintenanceStatus status) { this.status = status; }
    public BigDecimal getEstimatedCost() { return estimatedCost; }
    public void setEstimatedCost(BigDecimal estimatedCost) { this.estimatedCost = estimatedCost; }
    public BigDecimal getActualCost() { return actualCost; }
    public void setActualCost(BigDecimal actualCost) { this.actualCost = actualCost; }
    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public LocalDateTime getOpenedAt() { return openedAt; }
    public void setOpenedAt(LocalDateTime openedAt) { this.openedAt = openedAt; }
    public LocalDateTime getResolvedAt() { return resolvedAt; }
    public void setResolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final MaintenanceRequest m = new MaintenanceRequest();
        public Builder property(Property v) { m.property = v; return this; }
        public Builder tenant(Tenant v) { m.tenant = v; return this; }
        public Builder title(String v) { m.title = v; return this; }
        public Builder description(String v) { m.description = v; return this; }
        public Builder category(Category v) { m.category = v; return this; }
        public Builder priority(Priority v) { m.priority = v; return this; }
        public Builder status(MaintenanceStatus v) { m.status = v; return this; }
        public MaintenanceRequest build() { return m; }
    }

    public enum Category { PLUMBING, ELECTRICAL, HVAC, STRUCTURAL, APPLIANCE, OTHER }
    public enum Priority { LOW, MEDIUM, HIGH, EMERGENCY }
    public enum MaintenanceStatus { OPEN, IN_PROGRESS, RESOLVED, CANCELLED }
}
