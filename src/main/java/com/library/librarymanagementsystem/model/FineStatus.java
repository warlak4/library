package com.library.librarymanagementsystem.model;

/**
 * Статусы штрафов
 */
public enum FineStatus {
    UNPAID("Не оплачен"),
    PAID("Оплачен"),
    WAIVED("Отменен"),
    PARTIAL("Частично оплачен");
    
    private final String displayName;
    
    FineStatus(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
