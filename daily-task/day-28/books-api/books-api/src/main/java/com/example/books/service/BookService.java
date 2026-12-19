
package com.example.books.service;

import com.example.books.model.Book;
import org.springframework.stereotype.Service;

import com.example.books.dto.BookPatchRequest;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private Long nextId = 1L;

    public Book addBook(Book book) {
        book.setId(nextId++);
        books.add(book);
        return book;
    }

    public List<Book> getAllBooks() {
        return books;
    }

    public Book getBookById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Book updateBook(Long id, Book updatedBook) {
        Book existingBook = getBookById(id);

        if (existingBook == null) {
            return null;
        }

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setPrice(updatedBook.getPrice());
        existingBook.setIsbn(updatedBook.getIsbn());

        return existingBook;
    }

    public Book patchBook(Long id, BookPatchRequest request) {

        Book existingBook = getBookById(id);

        if (existingBook == null) {
            return null;
        }

        if (request.title() != null) {
            existingBook.setTitle(request.title());
        }

        if (request.author() != null) {
            existingBook.setAuthor(request.author());
        }

        if (request.price() != null) {
            existingBook.setPrice(request.price());
        }

        if (request.isbn() != null) {
            existingBook.setIsbn(request.isbn());
        }

        return existingBook;
    }

    public boolean deleteBook(Long id) {
        return books.removeIf(book -> book.getId().equals(id));
    }

    public List<Book> searchBooks(String title) {
        return books.stream()
                .filter(book -> book.getTitle()
                        .toLowerCase()
                        .contains(title.toLowerCase()))
                .toList();
    }
}
