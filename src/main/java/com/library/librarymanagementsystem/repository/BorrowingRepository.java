package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.model.Borrowing;
import com.library.librarymanagementsystem.model.BorrowingStatus;
import com.library.librarymanagementsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BorrowingRepository extends JpaRepository<Borrowing, Long> {
    
    List<Borrowing> findByUser(User user);
    
    List<Borrowing> findByUserId(User user);
    
    List<Borrowing> findByStatus(BorrowingStatus status);
    
    @Query("SELECT b FROM Borrowing b WHERE b.user.id = :userId AND b.status = :status")
    List<Borrowing> findByUserIdAndStatus(@Param("userId") Long userId, @Param("status") BorrowingStatus status);
    
    @Query("SELECT b FROM Borrowing b WHERE b.book.id = :bookId AND b.status = :status")
    List<Borrowing> findByBookIdAndStatus(@Param("bookId") Long bookId, @Param("status") BorrowingStatus status);
    
    @Query("SELECT b FROM Borrowing b WHERE b.dueDate < :date AND b.status = 'ACTIVE'")
    List<Borrowing> findOverdueBorrowings(@Param("date") LocalDate date);
    
    @Query("SELECT b FROM Borrowing b WHERE b.borrowDate >= :startDate AND b.borrowDate <= :endDate")
    List<Borrowing> findBorrowingsByDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    
    @Query("SELECT COUNT(b) FROM Borrowing b WHERE b.user.id = :userId AND b.status = 'ACTIVE'")
    Long countActiveBorrowingsByUserId(@Param("userId") Long userId);
}
