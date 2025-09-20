package com.library.librarymanagementsystem.controller;

import com.library.librarymanagementsystem.model.Publisher;
import com.library.librarymanagementsystem.service.PublisherService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/publishers")
@CrossOrigin(origins = "*")
public class PublisherController {
    
    @Autowired
    private PublisherService publisherService;
    
    @GetMapping
    public ResponseEntity<List<Publisher>> getAllPublishers() {
        List<Publisher> publishers = publisherService.getAllPublishers();
        return ResponseEntity.ok(publishers);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Publisher> getPublisherById(@PathVariable Long id) {
        return publisherService.getPublisherById(id)
                .map(publisher -> ResponseEntity.ok(publisher))
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Publisher> createPublisher(@Valid @RequestBody Publisher publisher) {
        Publisher createdPublisher = publisherService.createPublisher(publisher);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPublisher);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Publisher> updatePublisher(@PathVariable Long id, @Valid @RequestBody Publisher publisher) {
        Publisher updatedPublisher = publisherService.updatePublisher(id, publisher);
        return ResponseEntity.ok(updatedPublisher);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePublisher(@PathVariable Long id) {
        publisherService.deletePublisher(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Publisher>> searchPublishers(@RequestParam String name) {
        List<Publisher> publishers = publisherService.searchPublishersByName(name);
        return ResponseEntity.ok(publishers);
    }
    
    @GetMapping("/founded/{year}")
    public ResponseEntity<List<Publisher>> getPublishersByFoundedYear(@PathVariable Integer year) {
        List<Publisher> publishers = publisherService.getPublishersByFoundedYear(year);
        return ResponseEntity.ok(publishers);
    }
}
