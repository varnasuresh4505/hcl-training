
package com.example.books.service;

import com.example.books.dto.BookPatchRequest;
import com.example.books.model.Book;
import com.example.books.repository.BookRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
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

        return bookRepository.save(existingBook);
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

        return bookRepository.save(existingBook);
    }

    public boolean deleteBook(Long id) {

        if (!bookRepository.existsById(id)) {
            return false;
        }

        bookRepository.deleteById(id);
        return true;
    }

    public List<Book> searchBooks(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> searchBooksByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

    public List<Book> findBooksAbovePrice(double price) {
        return bookRepository.findBooksAbovePrice(price);
    }

    public List<Book> findBooksByAuthorNative(String author) {
        return bookRepository.findBooksByAuthorNative(author);
    }
}
