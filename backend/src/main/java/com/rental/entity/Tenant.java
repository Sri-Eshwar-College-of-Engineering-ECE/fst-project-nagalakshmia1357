package com.rental.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tenants")
public class Tenant {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @OneToOne(fetch = FetchType.LAZY) @JoinColumn(name = "user_id", nullable = false, unique = true) private User user;
    private String emergencyContact, emergencyPhone, idProofType, idProofNumber, occupation;
    private BigDecimal monthlyIncome;
    @Column(name = "credit_score") private Integer creditScore = 0;
    @Enumerated(EnumType.STRING) @Column(name = "risk_level") private RiskLevel riskLevel = RiskLevel.LOW;

    public Tenant() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getEmergencyContact() { return emergencyContact; }
    public void setEmergencyContact(String v) { this.emergencyContact = v; }
    public String getEmergencyPhone() { return emergencyPhone; }
    public void setEmergencyPhone(String v) { this.emergencyPhone = v; }
    public String getIdProofType() { return idProofType; }
    public void setIdProofType(String v) { this.idProofType = v; }
    public String getIdProofNumber() { return idProofNumber; }
    public void setIdProofNumber(String v) { this.idProofNumber = v; }
    public String getOccupation() { return occupation; }
    public void setOccupation(String v) { this.occupation = v; }
    public BigDecimal getMonthlyIncome() { return monthlyIncome; }
    public void setMonthlyIncome(BigDecimal v) { this.monthlyIncome = v; }
    public Integer getCreditScore() { return creditScore; }
    public void setCreditScore(Integer v) { this.creditScore = v; }
    public RiskLevel getRiskLevel() { return riskLevel; }
    public void setRiskLevel(RiskLevel v) { this.riskLevel = v; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final Tenant t = new Tenant();
        public Builder user(User v) { t.user = v; return this; }
        public Tenant build() { return t; }
    }

    public enum RiskLevel { LOW, MEDIUM, HIGH }
}
