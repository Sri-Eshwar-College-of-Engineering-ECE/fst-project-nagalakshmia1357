package com.rental.controller;

import com.rental.entity.Expense;
import com.rental.repository.ExpenseRepository;
import com.rental.entity.Property;
import com.rental.repository.PropertyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseRepository expenseRepository;
    private final PropertyRepository propertyRepository;

    @GetMapping("/property/{propertyId}")
    public ResponseEntity<List<Expense>> getByProperty(@PathVariable Long propertyId) {
        return ResponseEntity.ok(expenseRepository.findByPropertyId(propertyId));
    }

    @PostMapping
    public ResponseEntity<Expense> create(@RequestBody Map<String, Object> body) {
        Property property = propertyRepository.findById(
                Long.valueOf(body.get("propertyId").toString()))
                .orElseThrow(() -> new RuntimeException("Property not found"));

        Expense expense = Expense.builder()
                .property(property)
                .category(Expense.ExpenseCategory.valueOf(body.get("category").toString()))
                .amount(new BigDecimal(body.get("amount").toString()))
                .description(body.getOrDefault("description", "").toString())
                .expenseDate(LocalDate.parse(body.get("expenseDate").toString()))
                .build();
        return ResponseEntity.ok(expenseRepository.save(expense));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        expenseRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
