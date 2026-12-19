
package com.example.books.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

@JacksonXmlRootElement(localName = "book")
public record BookResponse(
        Long id,
        String title,
        String author,
        double price,
        String isbn
) {
}
