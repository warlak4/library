package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    
    @Query("SELECT a FROM Author a WHERE a.firstName LIKE %:name% OR a.lastName LIKE %:name%")
    List<Author> findByNameContaining(@Param("name") String name);
    
    @Query("SELECT a FROM Author a WHERE a.nationality = :nationality")
    List<Author> findByNationality(@Param("nationality") String nationality);
    
    @Query("SELECT a FROM Author a ORDER BY a.lastName, a.firstName")
    List<Author> findAllOrderByName();
}
