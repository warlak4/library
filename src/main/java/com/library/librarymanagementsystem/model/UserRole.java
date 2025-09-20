package com.library.librarymanagementsystem.model;

/**
 * Роли пользователей в системе
 */
public enum UserRole {
    ADMIN("Администратор"),
    LIBRARIAN("Библиотекарь"),
    READER("Читатель");
    
    private final String displayName;
    
    UserRole(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
