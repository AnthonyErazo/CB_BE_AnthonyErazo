package com.example.demo.common;

import java.time.Instant;
import java.util.Map;

/** Uniform error body returned for every failed request. */
public record ApiError(
        int status,
        String message,
        Instant timestamp,
        Map<String, String> fieldErrors
) {
    public static ApiError of(int status, String message) {
        return new ApiError(status, message, Instant.now(), Map.of());
    }

    public static ApiError of(int status, String message, Map<String, String> fieldErrors) {
        return new ApiError(status, message, Instant.now(), fieldErrors);
    }
}
