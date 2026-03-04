package com.bedrettin.finane_tracker.dto;

import jakarta.validation.constraints.Email;

public record AccountPatchRequest(
        String username,
        @Email String email,
        String password) {
}
