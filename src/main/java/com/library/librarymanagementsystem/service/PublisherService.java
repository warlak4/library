package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.model.Publisher;
import com.library.librarymanagementsystem.repository.PublisherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PublisherService {
    
    @Autowired
    private PublisherRepository publisherRepository;
    
    public List<Publisher> getAllPublishers() {
        return publisherRepository.findAllOrderByName();
    }
    
    public Optional<Publisher> getPublisherById(Long id) {
        return publisherRepository.findById(id);
    }
    
    public Publisher createPublisher(Publisher publisher) {
        return publisherRepository.save(publisher);
    }
    
    public Publisher updatePublisher(Long id, Publisher publisherDetails) {
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Издательство не найдено"));
        
        publisher.setName(publisherDetails.getName());
        publisher.setAddress(publisherDetails.getAddress());
        publisher.setPhone(publisherDetails.getPhone());
        publisher.setEmail(publisherDetails.getEmail());
        publisher.setWebsite(publisherDetails.getWebsite());
        publisher.setFoundedYear(publisherDetails.getFoundedYear());
        publisher.setDescription(publisherDetails.getDescription());
        
        return publisherRepository.save(publisher);
    }
    
    public void deletePublisher(Long id) {
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Издательство не найдено"));
        publisherRepository.delete(publisher);
    }
    
    public List<Publisher> searchPublishersByName(String name) {
        return publisherRepository.findByNameContaining(name);
    }
    
    public List<Publisher> getPublishersByFoundedYear(Integer year) {
        return publisherRepository.findByFoundedYear(year);
    }
}
