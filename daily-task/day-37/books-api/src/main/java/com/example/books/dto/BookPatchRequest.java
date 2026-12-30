package com.example.books.dto;

// Validation Annotations
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import com.example.books.validation.ValidIsbn;

public record BookPatchRequest(

        @Size(max = 100, message = "Title cannot exceed 100 characters")
        String title,

        @Size(max = 100, message = "Author cannot exceed 100 characters")
        String author,

        @Positive(message = "Price must be greater than zero")
        Double price,

        @ValidIsbn
        String isbn
) {
}