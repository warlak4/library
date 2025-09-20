package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.model.Borrowing;
import com.library.librarymanagementsystem.model.BorrowingStatus;
import com.library.librarymanagementsystem.service.BorrowingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/borrowings")
@CrossOrigin(origins = "*")
public class BorrowingController {
    
    @Autowired
    private BorrowingService borrowingService;
    
    @GetMapping
    public ResponseEntity<List<Borrowing>> getAllBorrowings() {
        List<Borrowing> borrowings = borrowingService.getAllBorrowings();
        return ResponseEntity.ok(borrowings);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Borrowing> getBorrowingById(@PathVariable Long id) {
        return borrowingService.getBorrowingById(id)
                .map(borrowing -> ResponseEntity.ok(borrowing))
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Borrowing> createBorrowing(@Valid @RequestBody Borrowing borrowing) {
        try {
            Borrowing createdBorrowing = borrowingService.createBorrowing(borrowing);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdBorrowing);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Borrowing> updateBorrowing(@PathVariable Long id, @Valid @RequestBody Borrowing borrowing) {
        try {
            Borrowing updatedBorrowing = borrowingService.updateBorrowing(id, borrowing);
            return ResponseEntity.ok(updatedBorrowing);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBorrowing(@PathVariable Long id) {
        try {
            borrowingService.deleteBorrowing(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Borrowing>> getBorrowingsByUser(@PathVariable Long userId) {
        List<Borrowing> borrowings = borrowingService.getBorrowingsByUserId(userId);
        return ResponseEntity.ok(borrowings);
    }
    
    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<Borrowing>> getBorrowingsByBook(@PathVariable Long bookId) {
        List<Borrowing> borrowings = borrowingService.getBorrowingsByBookId(bookId);
        return ResponseEntity.ok(borrowings);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Borrowing>> getBorrowingsByStatus(@PathVariable BorrowingStatus status) {
        List<Borrowing> borrowings = borrowingService.getBorrowingsByStatus(status);
        return ResponseEntity.ok(borrowings);
    }
    
    @GetMapping("/overdue")
    public ResponseEntity<List<Borrowing>> getOverdueBorrowings() {
        List<Borrowing> borrowings = borrowingService.getOverdueBorrowings();
        return ResponseEntity.ok(borrowings);
    }
    
    @PostMapping("/{id}/return")
    public ResponseEntity<Borrowing> returnBook(@PathVariable Long id) {
        try {
            Borrowing borrowing = borrowingService.returnBook(id);
            return ResponseEntity.ok(borrowing);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/date-range")
    public ResponseEntity<List<Borrowing>> getBorrowingsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        List<Borrowing> borrowings = borrowingService.getBorrowingsByDateRange(startDate, endDate);
        return ResponseEntity.ok(borrowings);
    }
}
