package com.example.books.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record AvailabilityRequest(
        @NotNull(message = "Availability value is required")
        Boolean available,

        @NotNull(message = "Expected version is required")
        @PositiveOrZero(message = "Expected version cannot be negative")
        Long expectedVersion
) {
}
