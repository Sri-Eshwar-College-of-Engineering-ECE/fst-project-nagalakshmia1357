package com.rental.service;

import com.rental.entity.Property;
import com.rental.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final PropertyRepository propertyRepository;
    private final RentPaymentRepository paymentRepository;
    private final ExpenseRepository expenseRepository;
    private final MaintenanceRequestRepository maintenanceRepository;

    public Map<String, Object> getDashboardSummary(Long ownerId) {
        List<Property> properties = propertyRepository.findByOwnerId(ownerId);
        long total = properties.size();
        long occupied = properties.stream().filter(p -> p.getStatus() == Property.PropertyStatus.OCCUPIED).count();
        long available = properties.stream().filter(p -> p.getStatus() == Property.PropertyStatus.AVAILABLE).count();
        double occupancyRate = total > 0 ? (occupied * 100.0 / total) : 0;

        LocalDate startOfMonth = LocalDate.now().withDayOfMonth(1);
        LocalDate endOfMonth = startOfMonth.plusMonths(1).minusDays(1);

        double totalIncome = properties.stream()
                .mapToDouble(p -> {
                    Double income = paymentRepository.getTotalCollectedByProperty(p.getId());
                    return income != null ? income : 0;
                }).sum();

        double totalExpenses = properties.stream()
                .mapToDouble(p -> {
                    Double exp = expenseRepository.getTotalExpensesByPropertyAndDateRange(
                            p.getId(), startOfMonth, endOfMonth);
                    return exp != null ? exp : 0;
                }).sum();

        long openMaintenance = maintenanceRepository.findByStatus(
                com.rental.entity.MaintenanceRequest.MaintenanceStatus.OPEN).size();
        long overduePayments = paymentRepository.findOverduePayments(LocalDate.now()).size();

        Map<String, Object> summary = new HashMap<>();
        summary.put("totalProperties", total);
        summary.put("occupiedProperties", occupied);
        summary.put("availableProperties", available);
        summary.put("occupancyRate", Math.round(occupancyRate * 100.0) / 100.0);
        summary.put("totalMonthlyIncome", totalIncome);
        summary.put("totalMonthlyExpenses", totalExpenses);
        summary.put("netIncome", totalIncome - totalExpenses);
        summary.put("openMaintenanceRequests", openMaintenance);
        summary.put("overduePayments", overduePayments);
        return summary;
    }

    public Map<String, Object> getRoiAnalysis(Long propertyId) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new RuntimeException("Property not found"));

        Double totalIncome = paymentRepository.getTotalCollectedByProperty(propertyId);
        if (totalIncome == null) totalIncome = 0.0;

        LocalDate start = LocalDate.now().minusYears(1);
        Double totalExpenses = expenseRepository.getTotalExpensesByPropertyAndDateRange(
                propertyId, start, LocalDate.now());
        if (totalExpenses == null) totalExpenses = 0.0;

        double netProfit = totalIncome - totalExpenses;
        double propertyValue = property.getRentAmount().doubleValue() * 12 * 10; // rough estimate
        double roiPercent = propertyValue > 0 ? (netProfit / propertyValue) * 100 : 0;

        Map<String, Object> roi = new HashMap<>();
        roi.put("propertyId", propertyId);
        roi.put("propertyTitle", property.getTitle());
        roi.put("totalIncome", totalIncome);
        roi.put("totalExpenses", totalExpenses);
        roi.put("netProfit", netProfit);
        roi.put("roiPercent", Math.round(roiPercent * 100.0) / 100.0);
        roi.put("monthlyRent", property.getRentAmount());
        return roi;
    }
}
