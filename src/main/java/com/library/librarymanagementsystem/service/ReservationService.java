package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.model.Book;
import com.library.librarymanagementsystem.model.Reservation;
import com.library.librarymanagementsystem.model.ReservationStatus;
import com.library.librarymanagementsystem.model.User;
import com.library.librarymanagementsystem.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ReservationService {
    
    @Autowired
    private ReservationRepository reservationRepository;
    
    @Autowired
    private BookService bookService;
    
    @Autowired
    private UserService userService;
    
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }
    
    public Optional<Reservation> getReservationById(Long id) {
        return reservationRepository.findById(id);
    }
    
    public Reservation createReservation(Reservation reservation) {
        // Проверяем, что пользователь существует
        User user = userService.getUserById(reservation.getUser().getId())
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        
        // Проверяем, что книга существует
        Book book = bookService.getBookById(reservation.getBook().getId())
                .orElseThrow(() -> new RuntimeException("Книга не найдена"));
        
        // Проверяем, что книга недоступна (иначе зачем резервировать)
        if (book.getAvailableCopies() > 0) {
            throw new RuntimeException("Книга доступна для выдачи, резервирование не требуется");
        }
        
        // Проверяем, что пользователь еще не резервировал эту книгу
        List<Reservation> existingReservations = reservationRepository.findByUserIdAndStatus(
                user.getId(), ReservationStatus.ACTIVE);
        boolean alreadyReserved = existingReservations.stream()
                .anyMatch(r -> r.getBook().getId().equals(book.getId()));
        
        if (alreadyReserved) {
            throw new RuntimeException("Пользователь уже резервировал эту книгу");
        }
        
        // Устанавливаем даты
        reservation.setReservationDate(LocalDate.now());
        reservation.setExpiryDate(LocalDate.now().plusDays(7)); // 7 дней на резервирование
        reservation.setStatus(ReservationStatus.ACTIVE);
        
        return reservationRepository.save(reservation);
    }
    
    public Reservation updateReservation(Long id, Reservation reservationDetails) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Резервирование не найдено"));
        
        reservation.setNotes(reservationDetails.getNotes());
        
        return reservationRepository.save(reservation);
    }
    
    public void deleteReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Резервирование не найдено"));
        reservationRepository.delete(reservation);
    }
    
    public Reservation fulfillReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Резервирование не найдено"));
        
        if (reservation.getStatus() != ReservationStatus.ACTIVE) {
            throw new RuntimeException("Резервирование неактивно");
        }
        
        reservation.setStatus(ReservationStatus.FULFILLED);
        return reservationRepository.save(reservation);
    }
    
    public List<Reservation> getReservationsByUserId(Long userId) {
        return reservationRepository.findByUserId(userService.getUserById(userId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден")));
    }
    
    public List<Reservation> getReservationsByBookId(Long bookId) {
        return reservationRepository.findByBookIdAndStatus(bookId, ReservationStatus.ACTIVE);
    }
    
    public List<Reservation> getReservationsByStatus(ReservationStatus status) {
        return reservationRepository.findByStatus(status);
    }
    
    public List<Reservation> getExpiredReservations() {
        return reservationRepository.findExpiredReservations(LocalDate.now());
    }
    
    public List<Reservation> getReservationsByDateRange(LocalDate startDate, LocalDate endDate) {
        return reservationRepository.findReservationsByDateRange(startDate, endDate);
    }
}
