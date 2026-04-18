package com.rental.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "expenses")
public class Expense {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "property_id", nullable = false) private Property property;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private ExpenseCategory category;
    @Column(nullable = false) private BigDecimal amount;
    private String description, receiptUrl;
    @Column(name = "expense_date", nullable = false) private LocalDate expenseDate;
    @Column(name = "created_at") private LocalDateTime createdAt = LocalDateTime.now();

    public Expense() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Property getProperty() { return property; }
    public void setProperty(Property property) { this.property = property; }
    public ExpenseCategory getCategory() { return category; }
    public void setCategory(ExpenseCategory category) { this.category = category; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getExpenseDate() { return expenseDate; }
    public void setExpenseDate(LocalDate expenseDate) { this.expenseDate = expenseDate; }
    public String getReceiptUrl() { return receiptUrl; }
    public void setReceiptUrl(String receiptUrl) { this.receiptUrl = receiptUrl; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final Expense e = new Expense();
        public Builder property(Property v) { e.property = v; return this; }
        public Builder category(ExpenseCategory v) { e.category = v; return this; }
        public Builder amount(BigDecimal v) { e.amount = v; return this; }
        public Builder description(String v) { e.description = v; return this; }
        public Builder expenseDate(LocalDate v) { e.expenseDate = v; return this; }
        public Expense build() { return e; }
    }

    public enum ExpenseCategory { MAINTENANCE, TAX, INSURANCE, UTILITY, MANAGEMENT, OTHER }
}
