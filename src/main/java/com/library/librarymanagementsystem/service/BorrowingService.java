package com.library.librarymanagementsystem.service;

import com.library.librarymanagementsystem.model.Book;
import com.library.librarymanagementsystem.model.Borrowing;
import com.library.librarymanagementsystem.model.BorrowingStatus;
import com.library.librarymanagementsystem.model.User;
import com.library.librarymanagementsystem.repository.BorrowingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BorrowingService {
    
    @Autowired
    private BorrowingRepository borrowingRepository;
    
    @Autowired
    private BookService bookService;
    
    @Autowired
    private UserService userService;
    
    public List<Borrowing> getAllBorrowings() {
        return borrowingRepository.findAll();
    }
    
    public Optional<Borrowing> getBorrowingById(Long id) {
        return borrowingRepository.findById(id);
    }
    
    public Borrowing createBorrowing(Borrowing borrowing) {
        // Проверяем, что пользователь существует
        User user = userService.getUserById(borrowing.getUser().getId())
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));
        
        // Проверяем, что книга существует
        Book book = bookService.getBookById(borrowing.getBook().getId())
                .orElseThrow(() -> new RuntimeException("Книга не найдена"));
        
        // Проверяем доступность книги
        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("Книга недоступна для выдачи");
        }
        
        // Проверяем, что пользователь не превышает лимит выдачи (например, 5 книг)
        Long activeBorrowings = borrowingRepository.countActiveBorrowingsByUserId(user.getId());
        if (activeBorrowings >= 5) {
            throw new RuntimeException("Пользователь превысил лимит выдачи книг");
        }
        
        // Устанавливаем даты
        borrowing.setBorrowDate(LocalDate.now());
        borrowing.setDueDate(LocalDate.now().plusDays(14)); // 14 дней на возврат
        borrowing.setStatus(BorrowingStatus.ACTIVE);
        
        // Уменьшаем количество доступных экземпляров
        bookService.updateAvailableCopies(book.getId(), -1);
        
        return borrowingRepository.save(borrowing);
    }
    
    public Borrowing updateBorrowing(Long id, Borrowing borrowingDetails) {
        Borrowing borrowing = borrowingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Выдача не найдена"));
        
        borrowing.setNotes(borrowingDetails.getNotes());
        borrowing.setFineAmount(borrowingDetails.getFineAmount());
        
        return borrowingRepository.save(borrowing);
    }
    
    public void deleteBorrowing(Long id) {
        Borrowing borrowing = borrowingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Выдача не найдена"));
        
        // Если книга еще не возвращена, увеличиваем количество доступных экземпляров
        if (borrowing.getStatus() == BorrowingStatus.ACTIVE) {
            bookService.updateAvailableCopies(borrowing.getBook().getId(), 1);
        }
        
        borrowingRepository.delete(borrowing);
    }
    
    public Borrowing returnBook(Long id) {
        Borrowing borrowing = borrowingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Выдача не найдена"));
        
        if (borrowing.getStatus() != BorrowingStatus.ACTIVE) {
            throw new RuntimeException("Книга уже возвращена");
        }
        
        borrowing.setReturnDate(LocalDate.now());
        borrowing.setStatus(BorrowingStatus.RETURNED);
        
        // Увеличиваем количество доступных экземпляров
        bookService.updateAvailableCopies(borrowing.getBook().getId(), 1);
        
        return borrowingRepository.save(borrowing);
    }
    
    public List<Borrowing> getBorrowingsByUserId(Long userId) {
        return borrowingRepository.findByUserId(userService.getUserById(userId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден")));
    }
    
    public List<Borrowing> getBorrowingsByBookId(Long bookId) {
        return borrowingRepository.findByBookIdAndStatus(bookId, BorrowingStatus.ACTIVE);
    }
    
    public List<Borrowing> getBorrowingsByStatus(BorrowingStatus status) {
        return borrowingRepository.findByStatus(status);
    }
    
    public List<Borrowing> getOverdueBorrowings() {
        return borrowingRepository.findOverdueBorrowings(LocalDate.now());
    }
    
    public List<Borrowing> getBorrowingsByDateRange(LocalDate startDate, LocalDate endDate) {
        return borrowingRepository.findBorrowingsByDateRange(startDate, endDate);
    }
}
