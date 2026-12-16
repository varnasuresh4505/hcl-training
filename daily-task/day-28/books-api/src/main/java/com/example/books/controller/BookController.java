
package com.example.books.controller;

import com.example.books.dto.BookRequest;
import com.example.books.dto.BookResponse;
import com.example.books.model.Book;
import com.example.books.service.BookService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.http.MediaType;

import com.example.books.dto.BookPatchRequest;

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
                book.getPrice()
        );
    }

    @PostMapping
    public ResponseEntity<BookResponse> addBook(
            @RequestBody BookRequest request) {

        Book book = new Book(
                null,
                request.title(),
                request.author(),
                request.price()
        );

        Book savedBook = bookService.addBook(book);

        return ResponseEntity
                .created(URI.create("/api/v1/books/" + savedBook.getId()))
                .body(convertToResponse(savedBook));
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> getAllBooks() {

        List<BookResponse> response = bookService.getAllBooks()
                .stream()
                .map(this::convertToResponse)
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> getBookById(
            @PathVariable Long id) {

        Book book = bookService.getBookById(id);

        if (book == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(convertToResponse(book));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> updateBook(
            @PathVariable Long id,
            @RequestBody BookRequest request) {

        Book updatedBook = new Book(
                id,
                request.title(),
                request.author(),
                request.price()
        );

        Book result = bookService.updateBook(id, updatedBook);

        if (result == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(convertToResponse(result));
    }

    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<BookResponse> patchBook(
            @PathVariable Long id,
            @RequestBody BookPatchRequest request) {

        Book updatedBook = bookService.patchBook(id, request);

        if (updatedBook == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(convertToResponse(updatedBook));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(
            @PathVariable Long id) {

        boolean deleted = bookService.deleteBook(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<BookResponse>> searchBooks(
            @RequestParam String title) {

        List<BookResponse> response = bookService.searchBooks(title)
                .stream()
                .map(this::convertToResponse)
                .toList();

        return ResponseEntity.ok(response);
    }
}
 