package com.rental.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "rent_payments")
public class RentPayment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "lease_id", nullable = false) private Lease lease;
    @Column(name = "amount_due", nullable = false) private BigDecimal amountDue;
    @Column(name = "amount_paid") private BigDecimal amountPaid;
    @Column(name = "late_fee") private BigDecimal lateFee = BigDecimal.ZERO;
    @Column(name = "due_date", nullable = false) private LocalDate dueDate;
    @Column(name = "paid_date") private LocalDate paidDate;
    @Enumerated(EnumType.STRING) @Column(name = "payment_method") private PaymentMethod paymentMethod = PaymentMethod.ONLINE;
    @Column(name = "transaction_ref") private String transactionRef;
    @Enumerated(EnumType.STRING) private PaymentStatus status = PaymentStatus.PENDING;
    private String notes;
    @Column(name = "created_at") private LocalDateTime createdAt = LocalDateTime.now();

    public RentPayment() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Lease getLease() { return lease; }
    public void setLease(Lease lease) { this.lease = lease; }
    public BigDecimal getAmountDue() { return amountDue; }
    public void setAmountDue(BigDecimal amountDue) { this.amountDue = amountDue; }
    public BigDecimal getAmountPaid() { return amountPaid; }
    public void setAmountPaid(BigDecimal amountPaid) { this.amountPaid = amountPaid; }
    public BigDecimal getLateFee() { return lateFee; }
    public void setLateFee(BigDecimal lateFee) { this.lateFee = lateFee; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public LocalDate getPaidDate() { return paidDate; }
    public void setPaidDate(LocalDate paidDate) { this.paidDate = paidDate; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }
    public String getTransactionRef() { return transactionRef; }
    public void setTransactionRef(String transactionRef) { this.transactionRef = transactionRef; }
    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final RentPayment r = new RentPayment();
        public Builder lease(Lease v) { r.lease = v; return this; }
        public Builder amountDue(BigDecimal v) { r.amountDue = v; return this; }
        public Builder amountPaid(BigDecimal v) { r.amountPaid = v; return this; }
        public Builder lateFee(BigDecimal v) { r.lateFee = v; return this; }
        public Builder dueDate(LocalDate v) { r.dueDate = v; return this; }
        public Builder paidDate(LocalDate v) { r.paidDate = v; return this; }
        public Builder paymentMethod(PaymentMethod v) { r.paymentMethod = v; return this; }
        public Builder transactionRef(String v) { r.transactionRef = v; return this; }
        public Builder status(PaymentStatus v) { r.status = v; return this; }
        public Builder notes(String v) { r.notes = v; return this; }
        public RentPayment build() { return r; }
    }

    public enum PaymentMethod { CASH, BANK_TRANSFER, UPI, CHEQUE, ONLINE }
    public enum PaymentStatus { PENDING, PAID, PARTIAL, OVERDUE }
}
