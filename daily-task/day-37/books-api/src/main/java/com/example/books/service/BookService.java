package com.example.books.service;

import com.example.books.dto.AvailabilityRequest;
import com.example.books.dto.BookPatchRequest;
import com.example.books.exception.BookNotFoundException;
import com.example.books.exception.VersionConflictException;
import com.example.books.model.Author;
import com.example.books.model.Book;
import com.example.books.repository.AuthorRepository;
import com.example.books.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    private Author getOrCreateAuthor(String authorName) {
        return authorRepository.findByNameIgnoreCase(authorName)
                .orElseGet(() -> authorRepository.save(new Author(null, authorName, null)));
    }

    @Transactional
    public Book addBook(Book book, String authorName) {
        book.setAuthor(getOrCreateAuthor(authorName));
        return bookRepository.save(book);
    }

    @Transactional(readOnly = true)
    public Page<Book> getAllBooks(Pageable pageable) {
        return bookRepository.findAllWithAuthor(pageable);
    }

    @Transactional(readOnly = true)
    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    @Transactional
    public Book updateBook(Long id, Book updatedBook, String authorName) {
        Book existingBook = getBookById(id);
        if (existingBook == null) return null;

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(getOrCreateAuthor(authorName));
        existingBook.setPrice(updatedBook.getPrice());
        existingBook.setIsbn(updatedBook.getIsbn());
        return bookRepository.save(existingBook);
    }

    @Transactional
    public Book patchBook(Long id, BookPatchRequest request) {
        Book existingBook = getBookById(id);
        if (existingBook == null) return null;

        if (request.title() != null) existingBook.setTitle(request.title());
        if (request.author() != null) existingBook.setAuthor(getOrCreateAuthor(request.author()));
        if (request.price() != null) existingBook.setPrice(request.price());
        if (request.isbn() != null) existingBook.setIsbn(request.isbn());
        return bookRepository.save(existingBook);
    }

    @Transactional
    public boolean deleteBook(Long id) {
        if (!bookRepository.existsById(id)) return false;
        bookRepository.deleteById(id);
        return true;
    }

    @Transactional(readOnly = true)
    public List<Book> searchBooks(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    @Transactional(readOnly = true)
    public List<Book> searchBooksByAuthor(String author) {
        return bookRepository.findByAuthor_NameContainingIgnoreCase(author);
    }

    @Transactional(readOnly = true)
    public List<Book> findBooksAbovePrice(double price) {
        return bookRepository.findBooksAbovePrice(price);
    }

    @Transactional(readOnly = true)
    public List<Book> findBooksByAuthorNative(String author) {
        return bookRepository.findBooksByAuthorNative(author);
    }

    @Transactional
    public Book updateAvailability(Long id, AvailabilityRequest request) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));

        // Client-side stale-version check; @Version also protects the actual DB update race.
        if (!book.getVersion().equals(request.expectedVersion())) {
            throw new VersionConflictException(
                    "Stale book version. Current version is " + book.getVersion()
                            + "; supplied version was " + request.expectedVersion());
        }

        book.setAvailable(request.available());
        return bookRepository.saveAndFlush(book);
    }
}
