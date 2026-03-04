package com.bedrettin.finane_tracker.dto;

import com.bedrettin.finane_tracker.enums.TxType;

import java.time.LocalDateTime;

public record CategoryResponse(
        Long id,
        Long budgetId,
        String title,
        TxType txType,
        String icon,
        LocalDateTime createdAt) {
}
