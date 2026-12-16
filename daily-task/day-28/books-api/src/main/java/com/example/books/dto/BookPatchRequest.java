package com.example.books.dto;

public record BookPatchRequest(
        String title,
        String author,
        Double price
) {
} 