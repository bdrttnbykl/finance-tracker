package com.bedrettin.finane_tracker.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponse(
        Long id,
        Long budgetId,
        Long categoryId,
        BigDecimal amount,
        String note,
        LocalDateTime createdAt) {
}
