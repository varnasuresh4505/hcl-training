
package com.example.books.dto;

public record BookRequest(
        String title,
        String author,
        double price
) { 
}
