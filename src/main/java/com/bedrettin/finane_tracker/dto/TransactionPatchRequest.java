package com.bedrettin.finane_tracker.dto;

import java.math.BigDecimal;

public record TransactionPatchRequest(
        Long budgetId,
        Long categoryId,
        BigDecimal amount,
        String note) {
}
