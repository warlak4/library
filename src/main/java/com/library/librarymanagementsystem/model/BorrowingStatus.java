package com.library.librarymanagementsystem.model;

/**
 * Статусы выдачи книг
 */
public enum BorrowingStatus {
    ACTIVE("Активная"),
    RETURNED("Возвращена"),
    OVERDUE("Просрочена"),
    LOST("Утеряна");
    
    private final String displayName;
    
    BorrowingStatus(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
