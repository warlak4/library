package com.library.librarymanagementsystem.repository;

import com.library.librarymanagementsystem.model.Reservation;
import com.library.librarymanagementsystem.model.ReservationStatus;
import com.library.librarymanagementsystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    
    List<Reservation> findByUser(User user);
    
    List<Reservation> findByUserId(User user);
    
    List<Reservation> findByStatus(ReservationStatus status);
    
    @Query("SELECT r FROM Reservation r WHERE r.user.id = :userId AND r.status = :status")
    List<Reservation> findByUserIdAndStatus(@Param("userId") Long userId, @Param("status") ReservationStatus status);
    
    @Query("SELECT r FROM Reservation r WHERE r.book.id = :bookId AND r.status = :status")
    List<Reservation> findByBookIdAndStatus(@Param("bookId") Long bookId, @Param("status") ReservationStatus status);
    
    @Query("SELECT r FROM Reservation r WHERE r.expiryDate < :date AND r.status = 'ACTIVE'")
    List<Reservation> findExpiredReservations(@Param("date") LocalDate date);
    
    @Query("SELECT r FROM Reservation r WHERE r.reservationDate >= :startDate AND r.reservationDate <= :endDate")
    List<Reservation> findReservationsByDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}
