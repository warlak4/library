# Структура проекта "Система управления библиотекой"

## Обзор проекта

**Тема:** Система управления библиотекой с REST API

**Функциональность:**
- ✅ CRUD операции для 8+ связанных таблиц
- ✅ Авторизация и регистрация пользователей  
- ✅ 3 роли пользователей с разным функционалом
- ✅ REST API для всех операций с БД
- ✅ Валидация данных
- ✅ Веб-интерфейс для управления

## Структура файлов

```
library-management-system/
├── pom.xml                                    # Maven конфигурация
├── README.md                                  # Основная документация
├── DATABASE_SCHEMA.md                         # Схема базы данных
├── PROJECT_STRUCTURE.md                       # Этот файл
├── run.bat                                    # Скрипт запуска для Windows
├── run.sh                                     # Скрипт запуска для Linux/Mac
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── library/
        │           └── librarymanagementsystem/
        │               ├── LibraryManagementSystemApplication.java
        │               ├── controller/
        │               │   ├── AuthController.java
        │               │   ├── BookController.java
        │               │   ├── UserController.java
        │               │   ├── AuthorController.java
        │               │   ├── PublisherController.java
        │               │   ├── CategoryController.java
        │               │   ├── BorrowingController.java
        │               │   ├── ReservationController.java
        │               │   ├── FineController.java
        │               │   └── WebController.java
        │               ├── model/
        │               │   ├── User.java
        │               │   ├── UserRole.java
        │               │   ├── Author.java
        │               │   ├── Publisher.java
        │               │   ├── Category.java
        │               │   ├── Book.java
        │               │   ├── Borrowing.java
        │               │   ├── BorrowingStatus.java
        │               │   ├── Reservation.java
        │               │   ├── ReservationStatus.java
        │               │   ├── Fine.java
        │               │   └── FineStatus.java
        │               ├── repository/
        │               │   ├── UserRepository.java
        │               │   ├── AuthorRepository.java
        │               │   ├── PublisherRepository.java
        │               │   ├── CategoryRepository.java
        │               │   ├── BookRepository.java
        │               │   ├── BorrowingRepository.java
        │               │   ├── ReservationRepository.java
        │               │   └── FineRepository.java
        │               ├── service/
        │               │   ├── UserService.java
        │               │   ├── BookService.java
        │               │   ├── AuthorService.java
        │               │   ├── PublisherService.java
        │               │   ├── CategoryService.java
        │               │   ├── BorrowingService.java
        │               │   ├── ReservationService.java
        │               │   └── FineService.java
        │               └── security/
        │                   ├── JwtUtil.java
        │                   ├── UserDetailsServiceImpl.java
        │                   ├── JwtAuthenticationFilter.java
        │                   └── SecurityConfig.java
        └── resources/
            ├── application.yml                # Конфигурация приложения
            ├── data.sql                       # Тестовые данные
            ├── templates/                     # HTML шаблоны
            │   ├── index.html
            │   ├── books.html
            │   ├── users.html
            │   ├── login.html
            │   └── register.html
            └── static/
                └── css/
                    └── style.css              # Стили CSS
```

## Описание компонентов

### 1. Модели данных (8 таблиц)
- **User** - Пользователи системы
- **Author** - Авторы книг  
- **Publisher** - Издательства
- **Category** - Категории книг
- **Book** - Книги
- **Borrowing** - Выдачи книг
- **Reservation** - Резервирования книг
- **Fine** - Штрафы

### 2. Репозитории
- JPA репозитории для работы с базой данных
- Кастомные запросы для поиска и фильтрации
- Связи между таблицами через JPA

### 3. Сервисы
- Бизнес-логика приложения
- Валидация данных
- Управление транзакциями
- Автоматическое управление копиями книг

### 4. REST API контроллеры
- **AuthController** - Аутентификация и регистрация
- **UserController** - Управление пользователями
- **BookController** - Управление книгами
- **AuthorController** - Управление авторами
- **PublisherController** - Управление издательствами
- **CategoryController** - Управление категориями
- **BorrowingController** - Управление выдачами
- **ReservationController** - Управление резервированиями
- **FineController** - Управление штрафами

### 5. Веб-контроллеры
- **WebController** - Веб-интерфейс (Thymeleaf)

### 6. Безопасность
- **JwtUtil** - Утилиты для работы с JWT токенами
- **UserDetailsServiceImpl** - Загрузка пользователей для Spring Security
- **JwtAuthenticationFilter** - Фильтр аутентификации
- **SecurityConfig** - Конфигурация безопасности

### 7. Веб-интерфейс
- **index.html** - Главная страница
- **books.html** - Управление книгами
- **users.html** - Управление пользователями
- **login.html** - Страница входа
- **register.html** - Страница регистрации
- **style.css** - Стили интерфейса

## Роли пользователей

### 1. ADMIN (Администратор)
- Полный доступ ко всем функциям
- Управление пользователями
- Управление всеми данными

### 2. LIBRARIAN (Библиотекарь)  
- Управление книгами, авторами, издательствами, категориями
- Обработка выдач и возвратов
- Управление резервированиями
- Просмотр и управление штрафами

### 3. READER (Читатель)
- Просмотр каталога книг
- Создание резервирований
- Просмотр своих выдач и резервирований

## Технологии

- **Backend:** Java 17, Spring Boot 3.2.0
- **Database:** H2 (в памяти)
- **Security:** Spring Security + JWT
- **Frontend:** Thymeleaf + Bootstrap 5
- **Build Tool:** Maven

## Запуск проекта

### Windows:
```cmd
run.bat
```

### Linux/Mac:
```bash
chmod +x run.sh
./run.sh
```

### Ручной запуск:
```bash
mvn clean install
mvn spring-boot:run
```

## Доступ к приложению

- **Веб-интерфейс:** http://localhost:8080
- **H2 Console:** http://localhost:8080/h2-console
- **API:** http://localhost:8080/api/

## Тестовые данные

При запуске автоматически загружаются:
- 4 пользователя (admin, librarian1, reader1, reader2)
- 8 категорий книг
- 5 издательств  
- 8 авторов
- 10 книг
- Примеры выдач, резервирований и штрафов

**Пароль для всех тестовых пользователей:** `password123`

## Особенности реализации

1. **JWT аутентификация** - безопасная работа с API
2. **Ролевая модель доступа** - разные права для разных ролей
3. **Валидация на всех уровнях** - от модели до контроллера
4. **RESTful API** - стандартизированные endpoints
5. **Адаптивный веб-интерфейс** - работает на всех устройствах
6. **Автоматическое управление копиями** - при выдаче/возврате книг
7. **Система штрафов** - автоматический расчет за просрочки
8. **Связанные таблицы** - 8 таблиц с внешними ключами
9. **Полный CRUD** - создание, чтение, обновление, удаление для всех сущностей
