package com.bedrettin.finane_tracker.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record TransactionUpdateRequest(
        @NotNull Long budgetId,
        @NotNull Long categoryId,
        @NotNull BigDecimal amount,
        String note) {
}
