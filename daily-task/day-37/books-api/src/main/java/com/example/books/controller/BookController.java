package com.example.books.controller;

import com.example.books.dto.AvailabilityRequest;
import com.example.books.dto.BookPatchRequest;
import com.example.books.dto.BookRequest;
import com.example.books.dto.BookResponse;
import com.example.books.model.Book;
import com.example.books.service.BookService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/books", produces = {
        MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE
})
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    private BookResponse toResponse(Book book) {
        return new BookResponse(book.getId(), book.getTitle(), book.getAuthor().getName(),
                book.getPrice(), book.getIsbn(), book.isAvailable(), book.getVersion());
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookResponse> addBook(@Valid @RequestBody BookRequest request) {
        Book book = new Book(null, request.title(), request.price(), request.isbn(), null);
        Book saved = bookService.addBook(book, request.author());
        return ResponseEntity.created(URI.create("/api/v1/books/" + saved.getId()))
                .body(toResponse(saved));
    }

    @Operation(summary = "Get books with pagination and sorting; authors are fetched with a join")
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<Page<BookResponse>> getAllBooks(
            @PageableDefault(size = 10, sort = "title") Pageable pageable) {
        Page<BookResponse> response = bookService.getAllBooks(pageable).map(this::toResponse);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<BookResponse> getBookById(@PathVariable Long id) {
        Book book = bookService.getBookById(id);
        return book == null ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(toResponse(book));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookResponse> updateBook(@PathVariable Long id,
                                                    @Valid @RequestBody BookRequest request) {
        Book updated = new Book(id, request.title(), request.price(), request.isbn(), null);
        Book result = bookService.updateBook(id, updated, request.author());
        return result == null ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(toResponse(result));
    }

    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookResponse> patchBook(@PathVariable Long id,
                                                   @Valid @RequestBody BookPatchRequest request) {
        Book result = bookService.patchBook(id, request);
        return result == null ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(toResponse(result));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        return bookService.deleteBook(id) ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<BookResponse>> searchBooks(@RequestParam String title) {
        return ResponseEntity.ok(bookService.searchBooks(title).stream().map(this::toResponse).toList());
    }

    @GetMapping("/search/author")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<BookResponse>> searchByAuthor(@RequestParam String author) {
        return ResponseEntity.ok(bookService.searchBooksByAuthor(author).stream().map(this::toResponse).toList());
    }

    @GetMapping("/search/price")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<BookResponse>> searchAbovePrice(@RequestParam double price) {
        return ResponseEntity.ok(bookService.findBooksAbovePrice(price).stream().map(this::toResponse).toList());
    }

    @GetMapping("/search/author/native")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<BookResponse>> searchByAuthorNative(@RequestParam String author) {
        return ResponseEntity.ok(bookService.findBooksByAuthorNative(author).stream().map(this::toResponse).toList());
    }

    @PutMapping(value = "/{id}/availability", consumes = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookResponse> updateAvailability(@PathVariable Long id,
            @Valid @RequestBody AvailabilityRequest request) {
        return ResponseEntity.ok(toResponse(bookService.updateAvailability(id, request)));
    }
}
