
package com.example.books.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import io.swagger.v3.oas.annotations.media.Schema;

@JacksonXmlRootElement(localName = "book")
@Schema(description = "Book details returned by the Books API")
public record BookResponse(

        @Schema(
                description = "Unique ID of the book",
                examples = {"1"}
        )
        Long id,

        @Schema(
                description = "Title of the boo",
                examples = {"Java Programming"}
        )
        String title,

        @Schema(
                description = "Name of the book author",
                examples = {"James Gosling"}
        )
        String author,

        @Schema(
                description = "Price of the book",
                examples = {"599.50"}
        )
        double price,

        @Schema(
                description = "ISBN number of the book",
                examples = {"9780306406157"}
        )
        String isbn

) {
}
