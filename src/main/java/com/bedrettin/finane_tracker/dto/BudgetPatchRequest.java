package com.bedrettin.finane_tracker.dto;

public record BudgetPatchRequest(
        Long ownerId,
        String title,
        String currency) {
}
