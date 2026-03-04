package com.bedrettin.finane_tracker.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AccountCreateRequest(
        @NotBlank String username,
        @Email @NotBlank String email,
        @NotBlank String password) {
}