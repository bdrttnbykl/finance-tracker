package com.bedrettin.finane_tracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BudgetUpdateRequest(
        @NotNull Long ownerId,
        @NotBlank String title,
        @NotBlank String currency) {
}
