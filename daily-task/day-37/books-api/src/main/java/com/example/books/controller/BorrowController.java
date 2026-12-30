package com.example.books.controller;

import com.example.books.dto.BorrowRequest;
import com.example.books.dto.BorrowResponse;
import com.example.books.model.BorrowRecord;
import com.example.books.service.BorrowService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/borrowings")
public class BorrowController {

    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<BorrowResponse> borrowBook(@Valid @RequestBody BorrowRequest request) {
        BorrowRecord record = borrowService.borrowBook(request);
        BorrowResponse response = new BorrowResponse(record.getId(), record.getBook().getId(),
                record.getBorrowerName(), record.getBorrowedAt(), record.isReturned());
        return ResponseEntity.created(URI.create("/api/v1/borrowings/" + record.getId())).body(response);
    }
}
