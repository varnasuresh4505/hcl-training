package com.example.books.dto;

// Validation Annotations
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import com.example.books.validation.ValidIsbn;

public record BookRequest(

        @NotBlank(message = "Title cannot be blank")
        @Size(max = 100, message = "Title cannot exceed 100 characters")
        String title,

        @NotBlank(message = "Author cannot be blank")
        @Size(max = 100, message = "Author cannot exceed 100 characters")
        String author,

        @Positive(message = "Price must be greater than zero")
        double price,

        @ValidIsbn
        String isbn
) {
}
