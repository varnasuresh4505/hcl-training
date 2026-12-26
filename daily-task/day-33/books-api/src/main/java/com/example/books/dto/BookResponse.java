package com.example.books.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import io.swagger.v3.oas.annotations.media.Schema;

@JacksonXmlRootElement(localName = "book")
@Schema(description = "Book details returned by the Books API")
public record BookResponse(
        Long id,
        String title,
        String author,
        double price,
        String isbn,
        boolean available,
        Long version
) {
}
