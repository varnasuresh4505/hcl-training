package com.example.books.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record BorrowRequest(
        @NotNull(message = "Book ID is required")
        @Positive(message = "Book ID must be positive")
        Long bookId,

        @NotBlank(message = "Borrower name is required")
        @Size(max = 100, message = "Borrower name cannot exceed 100 characters")
        String borrowerName,

        // Set true only to demonstrate transaction rollback.
        boolean simulateFailure
) {
}
