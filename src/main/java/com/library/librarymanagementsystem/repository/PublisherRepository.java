package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.model.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PublisherRepository extends JpaRepository<Publisher, Long> {
    
    @Query("SELECT p FROM Publisher p WHERE p.name LIKE %:name%")
    List<Publisher> findByNameContaining(@Param("name") String name);
    
    @Query("SELECT p FROM Publisher p WHERE p.foundedYear = :year")
    List<Publisher> findByFoundedYear(@Param("year") Integer year);
    
    @Query("SELECT p FROM Publisher p ORDER BY p.name")
    List<Publisher> findAllOrderByName();
}
