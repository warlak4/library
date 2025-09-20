package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.model.Borrowing;
import com.library.librarymanagementsystem.model.Fine;
import com.library.librarymanagementsystem.model.FineStatus;
import com.library.librarymanagementsystem.model.User;
import com.library.librarymanagementsystem.repository.FineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class FineService {
    
    @Autowired
    private FineRepository fineRepository;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private BorrowingService borrowingService;
    
    public List<Fine> getAllFines() {
        return fineRepository.findAll();
    }
    
    public Optional<Fine> getFineById(Long id) {
        return fineRepository.findById(id);
    }
    
    public Fine createFine(Fine fine) {
        // Проверяем, что пользователь существует
        User user = userService.getUserById(fine.getUser().getId())
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        
        // Если штраф связан с выдачей, проверяем её существование
        if (fine.getBorrowing() != null && fine.getBorrowing().getId() != null) {
            Borrowing borrowing = borrowingService.getBorrowingById(fine.getBorrowing().getId())
                    .orElseThrow(() -> new RuntimeException("Выдача не найдена"));
            fine.setBorrowing(borrowing);
        }
        
        fine.setStatus(FineStatus.UNPAID);
        fine.setDueDate(LocalDateTime.now().plusDays(30)); // 30 дней на оплату
        
        return fineRepository.save(fine);
    }
    
    public Fine updateFine(Long id, Fine fineDetails) {
        Fine fine = fineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Штраф не найден"));
        
        fine.setAmount(fineDetails.getAmount());
        fine.setReason(fineDetails.getReason());
        fine.setNotes(fineDetails.getNotes());
        
        return fineRepository.save(fine);
    }
    
    public void deleteFine(Long id) {
        Fine fine = fineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Штраф не найден"));
        fineRepository.delete(fine);
    }
    
    public Fine payFine(Long id) {
        Fine fine = fineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Штраф не найден"));
        
        if (fine.getStatus() == FineStatus.PAID) {
            throw new RuntimeException("Штраф уже оплачен");
        }
        
        fine.setStatus(FineStatus.PAID);
        fine.setPaidDate(LocalDateTime.now());
        
        return fineRepository.save(fine);
    }
    
    public Fine waiveFine(Long id) {
        Fine fine = fineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Штраф не найден"));
        
        fine.setStatus(FineStatus.WAIVED);
        fine.setNotes(fine.getNotes() + " (Штраф отменен администратором)");
        
        return fineRepository.save(fine);
    }
    
    public List<Fine> getFinesByUserId(Long userId) {
        return fineRepository.findByUserId(userService.getUserById(userId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден")));
    }
    
    public List<Fine> getFinesByStatus(FineStatus status) {
        return fineRepository.findByStatus(status);
    }
    
    public List<Fine> getOverdueFines() {
        return fineRepository.findOverdueFines(LocalDateTime.now());
    }
    
    public Double getTotalUnpaidFinesByUserId(Long userId) {
        Double total = fineRepository.getTotalUnpaidFinesByUserId(userId);
        return total != null ? total : 0.0;
    }
    
    public List<Fine> getFinesByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return fineRepository.findFinesByDateRange(startDate, endDate);
    }
    
    public void createOverdueFine(Borrowing borrowing) {
        // Создаем штраф за просрочку
        Fine fine = new Fine();
        fine.setUser(borrowing.getUser());
        fine.setBorrowing(borrowing);
        
        // Рассчитываем сумму штрафа (например, 10 рублей за день просрочки)
        long daysOverdue = java.time.temporal.ChronoUnit.DAYS.between(
                borrowing.getDueDate(), LocalDateTime.now().toLocalDate());
        double amount = daysOverdue * 10.0;
        
        fine.setAmount(amount);
        fine.setReason("Просрочка возврата книги на " + daysOverdue + " дней");
        
        createFine(fine);
    }
}
