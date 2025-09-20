package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.model.Author;
import com.library.librarymanagementsystem.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {
    
    @Autowired
    private AuthorRepository authorRepository;
    
    public List<Author> getAllAuthors() {
        return authorRepository.findAllOrderByName();
    }
    
    public Optional<Author> getAuthorById(Long id) {
        return authorRepository.findById(id);
    }
    
    public Author createAuthor(Author author) {
        return authorRepository.save(author);
    }
    
    public Author updateAuthor(Long id, Author authorDetails) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Автор не найден"));
        
        author.setFirstName(authorDetails.getFirstName());
        author.setLastName(authorDetails.getLastName());
        author.setMiddleName(authorDetails.getMiddleName());
        author.setBirthDate(authorDetails.getBirthDate());
        author.setDeathDate(authorDetails.getDeathDate());
        author.setBiography(authorDetails.getBiography());
        author.setNationality(authorDetails.getNationality());
        
        return authorRepository.save(author);
    }
    
    public void deleteAuthor(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Автор не найден"));
        authorRepository.delete(author);
    }
    
    public List<Author> searchAuthorsByName(String name) {
        return authorRepository.findByNameContaining(name);
    }
    
    public List<Author> getAuthorsByNationality(String nationality) {
        return authorRepository.findByNationality(nationality);
    }
}
