package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.model.Fine;
import com.library.librarymanagementsystem.model.FineStatus;
import com.library.librarymanagementsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface FineRepository extends JpaRepository<Fine, Long> {
    
    List<Fine> findByUser(User user);
    
    List<Fine> findByUserId(User user);
    
    List<Fine> findByStatus(FineStatus status);
    
    @Query("SELECT f FROM Fine f WHERE f.user.id = :userId AND f.status = :status")
    List<Fine> findByUserIdAndStatus(@Param("userId") Long userId, @Param("status") FineStatus status);
    
    @Query("SELECT f FROM Fine f WHERE f.dueDate < :date AND f.status = 'UNPAID'")
    List<Fine> findOverdueFines(@Param("date") LocalDateTime date);
    
    @Query("SELECT SUM(f.amount) FROM Fine f WHERE f.user.id = :userId AND f.status = 'UNPAID'")
    Double getTotalUnpaidFinesByUserId(@Param("userId") Long userId);
    
    @Query("SELECT f FROM Fine f WHERE f.createdAt >= :startDate AND f.createdAt <= :endDate")
    List<Fine> findFinesByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
}
