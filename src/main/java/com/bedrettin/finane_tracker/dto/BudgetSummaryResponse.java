package com.bedrettin.finane_tracker.dto;

import java.math.BigDecimal;

public record BudgetSummaryResponse(
        BigDecimal totalIncome,
        BigDecimal totalExpense,
        BigDecimal net) {
}