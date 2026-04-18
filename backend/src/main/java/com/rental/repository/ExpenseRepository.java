package com.rental.repository;

import com.rental.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByPropertyId(Long propertyId);

    @Query("SELECT SUM(e.amount) FROM Expense e WHERE e.property.id = :propertyId AND e.expenseDate BETWEEN :start AND :end")
    Double getTotalExpensesByPropertyAndDateRange(Long propertyId, LocalDate start, LocalDate end);

    @Query("SELECT e.category, SUM(e.amount) FROM Expense e WHERE e.property.id = :propertyId GROUP BY e.category")
    List<Object[]> getExpenseBreakdownByProperty(Long propertyId);
}
