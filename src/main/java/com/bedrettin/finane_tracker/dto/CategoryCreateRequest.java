package com.bedrettin.finane_tracker.dto;

import com.bedrettin.finane_tracker.enums.TxType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CategoryCreateRequest(
                @NotNull Long budgetId,
                @NotBlank String title,
                @NotNull TxType txType,
                String icon) {
}