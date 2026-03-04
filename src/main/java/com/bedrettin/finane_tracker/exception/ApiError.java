package com.bedrettin.finane_tracker.exception;

import org.springframework.http.HttpStatus;

public record ApiError(HttpStatus status, String message) {
}
