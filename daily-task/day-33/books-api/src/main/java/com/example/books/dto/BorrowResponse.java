package com.example.books.dto;

import java.time.LocalDateTime;

public record BorrowResponse(
        Long id,
        Long bookId,
        String borrowerName,
        LocalDateTime borrowedAt,
        boolean returned
) {
}
