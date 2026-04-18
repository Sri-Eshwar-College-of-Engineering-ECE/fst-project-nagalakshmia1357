package com.rental.controller;

import com.rental.entity.RentPayment;
import com.rental.service.RentPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class RentPaymentController {

    private final RentPaymentService paymentService;

    @GetMapping("/lease/{leaseId}")
    public ResponseEntity<List<RentPayment>> getByLease(@PathVariable Long leaseId) {
        return ResponseEntity.ok(paymentService.getPaymentsByLease(leaseId));
    }

    @GetMapping("/overdue")
    public ResponseEntity<List<RentPayment>> getOverdue() {
        return ResponseEntity.ok(paymentService.getOverduePayments());
    }

    @PostMapping
    public ResponseEntity<RentPayment> recordPayment(@RequestBody Map<String, Object> body) {
        return ResponseEntity.ok(paymentService.recordPayment(
                Long.valueOf(body.get("leaseId").toString()),
                new BigDecimal(body.get("amountPaid").toString()),
                body.get("paidDate") != null ? LocalDate.parse(body.get("paidDate").toString()) : null,
                body.get("paymentMethod") != null ?
                        RentPayment.PaymentMethod.valueOf(body.get("paymentMethod").toString()) :
                        RentPayment.PaymentMethod.ONLINE,
                body.getOrDefault("transactionRef", "").toString(),
                body.getOrDefault("notes", "").toString()
        ));
    }
}
