package com.bedrettin.finane_tracker.dto;

import java.time.LocalDateTime;

public record BudgetResponse(
        Long id,
        String title,
        String currency,
        Long ownerId,
        LocalDateTime createdAt) {
}
