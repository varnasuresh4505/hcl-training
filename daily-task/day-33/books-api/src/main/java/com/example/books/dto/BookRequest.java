
package com.example.books.dto;

// Validation Annotations
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import com.example.books.validation.ValidIsbn;

import io.swagger.v3.oas.annotations.media.Schema;

public record BookRequest(

        @Schema(
                description = "Title of the book",
                examples = {"Java Programming"}
        )
        @NotBlank(message = "Title cannot be blank")
        @Size(max = 100, message = "Title cannot exceed 100 characters")
        String title,

        @Schema(
                description = "Name of the book author",
                examples = {"James Gosling"}
        )
        @NotBlank(message = "Author cannot be blank")
        @Size(max = 100, message = "Author cannot exceed 100 characters")
        String author,

        @Schema(
                description = "Price of the book",
                examples = {"599.50"}
        )
        @Positive(message = "Price must be greater than zero")
        double price,

        @Schema(
                description = "Unique ISBN number of the book",
                examples = {"9780306406157"}
        )
        @ValidIsbn
        String isbn
) {
}
