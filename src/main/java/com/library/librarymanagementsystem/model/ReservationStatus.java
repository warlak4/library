package com.library.librarymanagementsystem.model;

/**
 * Статусы резервирования книг
 */
public enum ReservationStatus {
    ACTIVE("Активная"),
    FULFILLED("Выполнена"),
    EXPIRED("Истекла"),
    CANCELLED("Отменена");
    
    private final String displayName;
    
    ReservationStatus(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
