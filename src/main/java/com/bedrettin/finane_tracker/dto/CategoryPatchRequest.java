package com.bedrettin.finane_tracker.dto;

import com.bedrettin.finane_tracker.enums.TxType;

public record CategoryPatchRequest(
        Long budgetId,
        String title,
        TxType txType,
        String icon) {
}
