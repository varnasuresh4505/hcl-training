package com.example.books.service;

import com.example.books.dto.BorrowRequest;
import com.example.books.exception.BookNotAvailableException;
import com.example.books.exception.BookNotFoundException;
import com.example.books.model.Book;
import com.example.books.model.BorrowRecord;
import com.example.books.repository.BookRepository;
import com.example.books.repository.BorrowRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BorrowService {

    private final BookRepository bookRepository;
    private final BorrowRecordRepository borrowRecordRepository;

    public BorrowService(BookRepository bookRepository,
                         BorrowRecordRepository borrowRecordRepository) {
        this.bookRepository = bookRepository;
        this.borrowRecordRepository = borrowRecordRepository;
    }

    // Both database writes commit together or roll back together.
    @Transactional(rollbackFor = Exception.class)
    public BorrowRecord borrowBook(BorrowRequest request) {
        Book book = bookRepository.findById(request.bookId())
                .orElseThrow(() -> new BookNotFoundException(request.bookId()));

        if (!book.isAvailable()) {
            throw new BookNotAvailableException("This book is currently unavailable.");
        }

        book.setAvailable(false);
        bookRepository.saveAndFlush(book);

        BorrowRecord record = borrowRecordRepository.saveAndFlush(
                new BorrowRecord(book, request.borrowerName()));

        // Demo switch: throw after both writes to prove transaction rollback.
        if (request.simulateFailure()) {
            throw new IllegalStateException("Simulated failure after saving the borrowing record.");
        }

        return record;
    }
}
