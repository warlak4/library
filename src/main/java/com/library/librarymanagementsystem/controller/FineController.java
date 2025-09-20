package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.model.Fine;
import com.library.librarymanagementsystem.model.FineStatus;
import com.library.librarymanagementsystem.service.FineService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/fines")
@CrossOrigin(origins = "*")
public class FineController {
    
    @Autowired
    private FineService fineService;
    
    @GetMapping
    public ResponseEntity<List<Fine>> getAllFines() {
        List<Fine> fines = fineService.getAllFines();
        return ResponseEntity.ok(fines);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Fine> getFineById(@PathVariable Long id) {
        return fineService.getFineById(id)
                .map(fine -> ResponseEntity.ok(fine))
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Fine> createFine(@Valid @RequestBody Fine fine) {
        try {
            Fine createdFine = fineService.createFine(fine);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdFine);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Fine> updateFine(@PathVariable Long id, @Valid @RequestBody Fine fine) {
        try {
            Fine updatedFine = fineService.updateFine(id, fine);
            return ResponseEntity.ok(updatedFine);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFine(@PathVariable Long id) {
        try {
            fineService.deleteFine(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Fine>> getFinesByUser(@PathVariable Long userId) {
        List<Fine> fines = fineService.getFinesByUserId(userId);
        return ResponseEntity.ok(fines);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Fine>> getFinesByStatus(@PathVariable FineStatus status) {
        List<Fine> fines = fineService.getFinesByStatus(status);
        return ResponseEntity.ok(fines);
    }
    
    @GetMapping("/overdue")
    public ResponseEntity<List<Fine>> getOverdueFines() {
        List<Fine> fines = fineService.getOverdueFines();
        return ResponseEntity.ok(fines);
    }
    
    @GetMapping("/user/{userId}/total-unpaid")
    public ResponseEntity<Double> getTotalUnpaidFinesByUser(@PathVariable Long userId) {
        Double total = fineService.getTotalUnpaidFinesByUserId(userId);
        return ResponseEntity.ok(total);
    }
    
    @PostMapping("/{id}/pay")
    public ResponseEntity<Fine> payFine(@PathVariable Long id) {
        try {
            Fine fine = fineService.payFine(id);
            return ResponseEntity.ok(fine);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/{id}/waive")
    public ResponseEntity<Fine> waiveFine(@PathVariable Long id) {
        try {
            Fine fine = fineService.waiveFine(id);
            return ResponseEntity.ok(fine);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/date-range")
    public ResponseEntity<List<Fine>> getFinesByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        List<Fine> fines = fineService.getFinesByDateRange(startDate, endDate);
        return ResponseEntity.ok(fines);
    }
}
