package com.rental.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "leases")
public class Lease {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "property_id", nullable = false) private Property property;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "tenant_id", nullable = false) private Tenant tenant;
    @Column(name = "start_date", nullable = false) private LocalDate startDate;
    @Column(name = "end_date", nullable = false) private LocalDate endDate;
    @Column(name = "monthly_rent", nullable = false) private BigDecimal monthlyRent;
    @Column(name = "security_deposit") private BigDecimal securityDeposit;
    @Column(name = "rent_due_day") private Integer rentDueDay = 1;
    @Column(name = "late_fee_percent") private BigDecimal lateFeePercent = new BigDecimal("5.00");
    @Enumerated(EnumType.STRING) private LeaseStatus status = LeaseStatus.PENDING;
    @Column(name = "agreement_pdf_url") private String agreementPdfUrl;
    @Column(name = "created_at") private LocalDateTime createdAt = LocalDateTime.now();

    public Lease() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Property getProperty() { return property; }
    public void setProperty(Property property) { this.property = property; }
    public Tenant getTenant() { return tenant; }
    public void setTenant(Tenant tenant) { this.tenant = tenant; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public BigDecimal getMonthlyRent() { return monthlyRent; }
    public void setMonthlyRent(BigDecimal monthlyRent) { this.monthlyRent = monthlyRent; }
    public BigDecimal getSecurityDeposit() { return securityDeposit; }
    public void setSecurityDeposit(BigDecimal securityDeposit) { this.securityDeposit = securityDeposit; }
    public Integer getRentDueDay() { return rentDueDay; }
    public void setRentDueDay(Integer rentDueDay) { this.rentDueDay = rentDueDay; }
    public BigDecimal getLateFeePercent() { return lateFeePercent; }
    public void setLateFeePercent(BigDecimal lateFeePercent) { this.lateFeePercent = lateFeePercent; }
    public LeaseStatus getStatus() { return status; }
    public void setStatus(LeaseStatus status) { this.status = status; }
    public String getAgreementPdfUrl() { return agreementPdfUrl; }
    public void setAgreementPdfUrl(String agreementPdfUrl) { this.agreementPdfUrl = agreementPdfUrl; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final Lease l = new Lease();
        public Builder property(Property v) { l.property = v; return this; }
        public Builder tenant(Tenant v) { l.tenant = v; return this; }
        public Builder startDate(LocalDate v) { l.startDate = v; return this; }
        public Builder endDate(LocalDate v) { l.endDate = v; return this; }
        public Builder monthlyRent(BigDecimal v) { l.monthlyRent = v; return this; }
        public Builder securityDeposit(BigDecimal v) { l.securityDeposit = v; return this; }
        public Builder rentDueDay(Integer v) { l.rentDueDay = v; return this; }
        public Builder lateFeePercent(BigDecimal v) { l.lateFeePercent = v; return this; }
        public Builder status(LeaseStatus v) { l.status = v; return this; }
        public Lease build() { return l; }
    }

    public enum LeaseStatus { ACTIVE, EXPIRED, TERMINATED, PENDING }
}
