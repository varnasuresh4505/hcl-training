
package com.example.books.controller;

import com.example.books.dto.BookRequest;
import com.example.books.dto.BookResponse;
import com.example.books.dto.BookPatchRequest;
import com.example.books.model.Book;
import com.example.books.service.BookService;

import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Content;

import jakarta.validation.Valid;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(
        value = "/api/v1/books",
        produces = {
                MediaType.APPLICATION_JSON_VALUE,
                MediaType.APPLICATION_XML_VALUE
        }
)
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    private BookResponse convertToResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getPrice(),
                book.getIsbn()
        );
    }

    @Operation(
            summary = "Add a new book",
            description = "Creates a new book and adds it to the library."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Book created successfully",
                    content = @Content(
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "id": 1,
                                                "title": "Java Programming",
                                                "author": "James Gosling",
                                                "price": 599.50,
                                                "isbn": "9780306406157"
                                            }
                                            """
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid book details"
            )
    })
    @PostMapping
    public ResponseEntity<BookResponse> addBook(

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Enter the book details",
                    content = @Content(
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "title": "Java Programming",
                                                "author": "James Gosling",
                                                "price": 599.50,
                                                "isbn": "9780306406157"
                                            }
                                            """
                            )
                    )
            )
            @Valid @RequestBody BookRequest request) {

        Book book = new Book(
                null,
                request.title(),
                request.author(),
                request.price()
        );

        book.setIsbn(request.isbn());

        Book savedBook = bookService.addBook(book);

        return ResponseEntity
                .created(URI.create("/api/v1/books/" + savedBook.getId()))
                .body(convertToResponse(savedBook));
    }

    @Operation(
            summary = "Get all books",
            description = "Retrieves the list of all books."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Books retrieved successfully"
            )
    })
    @GetMapping
    public ResponseEntity<List<BookResponse>> getAllBooks() {

        List<BookResponse> response = bookService.getAllBooks()
                .stream()
                .map(this::convertToResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Get book by ID",
            description = "Retrieves a book using its unique ID."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Book found successfully"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Book not found",
                    content = @Content(
                            examples = @ExampleObject(
                                    value = """
                                            {
                                                "status": 404,
                                                "title": "Not Found",
                                                "detail": "Book not found with the given ID"
                                            }
                                            """
                            )
                    )
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getBookById(
            @PathVariable Long id) {

        Book book = bookService.getBookById(id);

        if (book == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(convertToResponse(book));
    }

    @Operation(
            summary = "Update a book",
            description = "Updates all book details for the specified book ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Book updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid book details"),
            @ApiResponse(responseCode = "404", description = "Book not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookRequest request) {

        Book updatedBook = new Book(
                id,
                request.title(),
                request.author(),
                request.price()
        );

        updatedBook.setIsbn(request.isbn());

        Book result = bookService.updateBook(id, updatedBook);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(convertToResponse(result));
    }

    @Operation(
            summary = "Partially update a book",
            description = "Updates only the provided book fields."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Book updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid book details"),
            @ApiResponse(responseCode = "404", description = "Book not found")
    })
    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<BookResponse> patchBook(
            @PathVariable Long id,
            @Valid @RequestBody BookPatchRequest request) {

        Book updatedBook = bookService.patchBook(id, request);

        if (updatedBook == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(convertToResponse(updatedBook));
    }

    @Operation(
            summary = "Delete a book",
            description = "Deletes a book using its unique ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Book deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Book not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(
            @PathVariable Long id) {

        boolean deleted = bookService.deleteBook(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Search books",
            description = "Searches for books using the title."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Search completed successfully"
            )
    })
    @GetMapping("/search")
    public ResponseEntity<List<BookResponse>> searchBooks(
            @RequestParam String title) {

        List<BookResponse> response = bookService.searchBooks(title)
                .stream()
                .map(this::convertToResponse)
                .toList();

        return ResponseEntity.ok(response);
    }


    @GetMapping("/search/author")
    public ResponseEntity<List<BookResponse>> searchByAuthor(
            @RequestParam String author) {

        List<BookResponse> response = bookService.searchBooksByAuthor(author)
                .stream()
                .map(this::convertToResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/search/price")
    public ResponseEntity<List<BookResponse>> searchAbovePrice(
            @RequestParam double price) {

        List<BookResponse> response = bookService.findBooksAbovePrice(price)
                .stream()
                .map(this::convertToResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/search/author/native")
    public ResponseEntity<List<BookResponse>> searchByAuthorNative(
            @RequestParam String author) {

        List<BookResponse> response = bookService.findBooksByAuthorNative(author)
                .stream()
                .map(this::convertToResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

}
