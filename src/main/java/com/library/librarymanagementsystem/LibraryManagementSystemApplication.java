package com.library.librarymanagementsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Главный класс приложения "Система управления библиотекой"
 * 
 * Тема проекта: Система управления библиотекой с REST API
 * 
 * Функциональность:
 * - CRUD операции для 8+ связанных таблиц
 * - Авторизация и регистрация пользователей
 * - 3 роли пользователей с разным функционалом
 * - REST API для всех операций с БД
 * - Валидация данных
 */
@SpringBootApplication
public class LibraryManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(LibraryManagementSystemApplication.class, args);
    }
}
