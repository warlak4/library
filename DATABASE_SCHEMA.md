# Схема базы данных - Система управления библиотекой

## Логическая модель (ER-диаграмма)

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│     USERS       │    │     AUTHORS     │    │   PUBLISHERS    │
├─────────────────┤    ├─────────────────┤    ├─────────────────┤
│ id (PK)         │    │ id (PK)         │    │ id (PK)         │
│ username (UK)   │    │ first_name      │    │ name            │
│ email (UK)      │    │ last_name       │    │ address         │
│ password        │    │ middle_name     │    │ phone           │
│ first_name      │    │ birth_date      │    │ email           │
│ last_name       │    │ death_date      │    │ website         │
│ phone_number    │    │ biography       │    │ founded_year    │
│ address         │    │ nationality     │    │ description     │
│ role            │    │ created_at      │    │ created_at      │
│ is_active       │    │ updated_at      │    │ updated_at      │
│ created_at      │    └─────────────────┘    └─────────────────┘
│ updated_at      │             │                       │
└─────────────────┘             │                       │
         │                      │                       │
         │                      │                       │
         │              ┌───────▼───────┐               │
         │              │    BOOKS      │               │
         │              ├───────────────┤               │
         │              │ id (PK)       │               │
         │              │ title         │               │
         │              │ isbn (UK)     │               │
         │              │ description   │               │
         │              │ author_id (FK)│◄──────────────┘
         │              │ publisher_id  │
         │              │ category_id   │
         │              │ publication_  │
         │              │   date        │
         │              │ page_count    │
         │              │ language      │
         │              │ price         │
         │              │ total_copies  │
         │              │ available_    │
         │              │   copies      │
         │              │ created_at    │
         │              │ updated_at    │
         │              └───────────────┘
         │                       │
         │                       │
         │              ┌────────▼────────┐
         │              │   CATEGORIES    │
         │              ├─────────────────┤
         │              │ id (PK)         │
         │              │ name (UK)       │
         │              │ description     │
         │              │ created_at      │
         │              │ updated_at      │
         │              └─────────────────┘
         │
         │
    ┌────▼────┐    ┌─────────────┐
    │BORROWINGS│    │RESERVATIONS│
    ├──────────┤    ├─────────────┤
    │ id (PK)  │    │ id (PK)     │
    │ user_id  │    │ user_id     │
    │ book_id  │    │ book_id     │
    │ borrow_  │    │ reservation │
    │   date   │    │   date      │
    │ due_date │    │ expiry_date │
    │ return_  │    │ status      │
    │   date   │    │ notes       │
    │ status   │    │ created_at  │
    │ fine_    │    │ updated_at  │
    │  amount  │    └─────────────┘
    │ notes    │
    │ created_ │
    │   at     │
    │ updated_ │
    │   at     │
    └──────────┘
         │
         │
    ┌────▼────┐
    │  FINES  │
    ├─────────┤
    │ id (PK) │
    │ user_id │
    │ borrow_ │
    │ ing_id  │
    │ amount  │
    │ reason  │
    │ status  │
    │ due_date│
    │ paid_   │
    │  date   │
    │ notes   │
    │ created │
    │   _at   │
    │ updated │
    │   _at   │
    └─────────┘
```

## Физическая модель (таблицы)

### 1. USERS (Пользователи)
- **Назначение**: Хранение информации о пользователях системы
- **Ключи**: 
  - Первичный: `id`
  - Уникальные: `username`, `email`
- **Связи**: 
  - Один-ко-многим с BORROWINGS
  - Один-ко-многим с RESERVATIONS
  - Один-ко-многим с FINES

### 2. AUTHORS (Авторы)
- **Назначение**: Хранение информации об авторах книг
- **Ключи**: 
  - Первичный: `id`
- **Связи**: 
  - Один-ко-многим с BOOKS

### 3. PUBLISHERS (Издательства)
- **Назначение**: Хранение информации об издательствах
- **Ключи**: 
  - Первичный: `id`
- **Связи**: 
  - Один-ко-многим с BOOKS

### 4. CATEGORIES (Категории)
- **Назначение**: Хранение категорий книг
- **Ключи**: 
  - Первичный: `id`
  - Уникальный: `name`
- **Связи**: 
  - Один-ко-многим с BOOKS

### 5. BOOKS (Книги)
- **Назначение**: Хранение информации о книгах
- **Ключи**: 
  - Первичный: `id`
  - Уникальный: `isbn`
  - Внешние: `author_id`, `publisher_id`, `category_id`
- **Связи**: 
  - Многие-к-одному с AUTHORS
  - Многие-к-одному с PUBLISHERS
  - Многие-к-одному с CATEGORIES
  - Один-ко-многим с BORROWINGS
  - Один-ко-многим с RESERVATIONS

### 6. BORROWINGS (Выдачи)
- **Назначение**: Хранение информации о выдачах книг
- **Ключи**: 
  - Первичный: `id`
  - Внешние: `user_id`, `book_id`
- **Связи**: 
  - Многие-к-одному с USERS
  - Многие-к-одному с BOOKS
  - Один-ко-многим с FINES

### 7. RESERVATIONS (Резервирования)
- **Назначение**: Хранение информации о резервированиях книг
- **Ключи**: 
  - Первичный: `id`
  - Внешние: `user_id`, `book_id`
- **Связи**: 
  - Многие-к-одному с USERS
  - Многие-к-одному с BOOKS

### 8. FINES (Штрафы)
- **Назначение**: Хранение информации о штрафах
- **Ключи**: 
  - Первичный: `id`
  - Внешние: `user_id`, `borrowing_id`
- **Связи**: 
  - Многие-к-одному с USERS
  - Многие-к-одному с BORROWINGS

## Словарь данных

### Пользователи (USERS)
| Поле | Тип | Описание | Ограничения |
|------|-----|----------|-------------|
| id | BIGINT | Уникальный идентификатор | PRIMARY KEY, AUTO_INCREMENT |
| username | VARCHAR(50) | Имя пользователя | NOT NULL, UNIQUE |
| email | VARCHAR(100) | Email адрес | NOT NULL, UNIQUE |
| password | VARCHAR(255) | Хешированный пароль | NOT NULL |
| first_name | VARCHAR(100) | Имя | NOT NULL |
| last_name | VARCHAR(100) | Фамилия | NOT NULL |
| phone_number | VARCHAR(20) | Номер телефона | NULL |
| address | TEXT | Адрес | NULL |
| role | ENUM | Роль пользователя | NOT NULL (ADMIN, LIBRARIAN, READER) |
| is_active | BOOLEAN | Активен ли пользователь | NOT NULL, DEFAULT TRUE |
| created_at | TIMESTAMP | Дата создания | NOT NULL |
| updated_at | TIMESTAMP | Дата обновления | NOT NULL |

### Авторы (AUTHORS)
| Поле | Тип | Описание | Ограничения |
|------|-----|----------|-------------|
| id | BIGINT | Уникальный идентификатор | PRIMARY KEY, AUTO_INCREMENT |
| first_name | VARCHAR(100) | Имя автора | NOT NULL |
| last_name | VARCHAR(100) | Фамилия автора | NOT NULL |
| middle_name | VARCHAR(100) | Отчество | NULL |
| birth_date | DATE | Дата рождения | NULL |
| death_date | DATE | Дата смерти | NULL |
| biography | TEXT | Биография | NULL |
| nationality | VARCHAR(50) | Национальность | NULL |
| created_at | TIMESTAMP | Дата создания | NOT NULL |
| updated_at | TIMESTAMP | Дата обновления | NOT NULL |

### Издательства (PUBLISHERS)
| Поле | Тип | Описание | Ограничения |
|------|-----|----------|-------------|
| id | BIGINT | Уникальный идентификатор | PRIMARY KEY, AUTO_INCREMENT |
| name | VARCHAR(200) | Название издательства | NOT NULL |
| address | TEXT | Адрес | NULL |
| phone | VARCHAR(20) | Телефон | NULL |
| email | VARCHAR(100) | Email | NULL |
| website | VARCHAR(255) | Веб-сайт | NULL |
| founded_year | INT | Год основания | NULL |
| description | TEXT | Описание | NULL |
| created_at | TIMESTAMP | Дата создания | NOT NULL |
| updated_at | TIMESTAMP | Дата обновления | NOT NULL |

### Категории (CATEGORIES)
| Поле | Тип | Описание | Ограничения |
|------|-----|----------|-------------|
| id | BIGINT | Уникальный идентификатор | PRIMARY KEY, AUTO_INCREMENT |
| name | VARCHAR(100) | Название категории | NOT NULL, UNIQUE |
| description | TEXT | Описание | NULL |
| created_at | TIMESTAMP | Дата создания | NOT NULL |
| updated_at | TIMESTAMP | Дата обновления | NOT NULL |

### Книги (BOOKS)
| Поле | Тип | Описание | Ограничения |
|------|-----|----------|-------------|
| id | BIGINT | Уникальный идентификатор | PRIMARY KEY, AUTO_INCREMENT |
| title | VARCHAR(300) | Название книги | NOT NULL |
| isbn | VARCHAR(17) | ISBN | NOT NULL, UNIQUE |
| description | TEXT | Описание | NULL |
| author_id | BIGINT | ID автора | NOT NULL, FOREIGN KEY |
| publisher_id | BIGINT | ID издательства | NOT NULL, FOREIGN KEY |
| category_id | BIGINT | ID категории | NOT NULL, FOREIGN KEY |
| publication_date | DATE | Дата публикации | NULL |
| page_count | INT | Количество страниц | NULL, CHECK > 0 |
| language | VARCHAR(50) | Язык | NULL |
| price | DECIMAL(10,2) | Цена | NULL |
| total_copies | INT | Общее количество экземпляров | NOT NULL, DEFAULT 1 |
| available_copies | INT | Доступно экземпляров | NOT NULL, DEFAULT 1 |
| created_at | TIMESTAMP | Дата создания | NOT NULL |
| updated_at | TIMESTAMP | Дата обновления | NOT NULL |

### Выдачи (BORROWINGS)
| Поле | Тип | Описание | Ограничения |
|------|-----|----------|-------------|
| id | BIGINT | Уникальный идентификатор | PRIMARY KEY, AUTO_INCREMENT |
| user_id | BIGINT | ID пользователя | NOT NULL, FOREIGN KEY |
| book_id | BIGINT | ID книги | NOT NULL, FOREIGN KEY |
| borrow_date | DATE | Дата выдачи | NOT NULL |
| due_date | DATE | Дата возврата | NOT NULL |
| return_date | DATE | Фактическая дата возврата | NULL |
| status | ENUM | Статус выдачи | NOT NULL (ACTIVE, RETURNED, OVERDUE, LOST) |
| fine_amount | DECIMAL(10,2) | Сумма штрафа | DEFAULT 0.00 |
| notes | TEXT | Заметки | NULL |
| created_at | TIMESTAMP | Дата создания | NOT NULL |
| updated_at | TIMESTAMP | Дата обновления | NOT NULL |

### Резервирования (RESERVATIONS)
| Поле | Тип | Описание | Ограничения |
|------|-----|----------|-------------|
| id | BIGINT | Уникальный идентификатор | PRIMARY KEY, AUTO_INCREMENT |
| user_id | BIGINT | ID пользователя | NOT NULL, FOREIGN KEY |
| book_id | BIGINT | ID книги | NOT NULL, FOREIGN KEY |
| reservation_date | DATE | Дата резервирования | NOT NULL |
| expiry_date | DATE | Дата истечения | NOT NULL |
| status | ENUM | Статус резервирования | NOT NULL (ACTIVE, FULFILLED, EXPIRED, CANCELLED) |
| notes | TEXT | Заметки | NULL |
| created_at | TIMESTAMP | Дата создания | NOT NULL |
| updated_at | TIMESTAMP | Дата обновления | NOT NULL |

### Штрафы (FINES)
| Поле | Тип | Описание | Ограничения |
|------|-----|----------|-------------|
| id | BIGINT | Уникальный идентификатор | PRIMARY KEY, AUTO_INCREMENT |
| user_id | BIGINT | ID пользователя | NOT NULL, FOREIGN KEY |
| borrowing_id | BIGINT | ID выдачи | NULL, FOREIGN KEY |
| amount | DECIMAL(10,2) | Сумма штрафа | NOT NULL, CHECK >= 0 |
| reason | TEXT | Причина штрафа | NULL |
| status | ENUM | Статус штрафа | NOT NULL (UNPAID, PAID, WAIVED, PARTIAL) |
| due_date | TIMESTAMP | Срок оплаты | NULL |
| paid_date | TIMESTAMP | Дата оплаты | NULL |
| notes | TEXT | Заметки | NULL |
| created_at | TIMESTAMP | Дата создания | NOT NULL |
| updated_at | TIMESTAMP | Дата обновления | NOT NULL |

## Индексы

### Основные индексы:
- `idx_users_username` на `users.username`
- `idx_users_email` на `users.email`
- `idx_books_isbn` на `books.isbn`
- `idx_books_title` на `books.title`
- `idx_borrowings_user_id` на `borrowings.user_id`
- `idx_borrowings_book_id` на `borrowings.book_id`
- `idx_borrowings_status` на `borrowings.status`
- `idx_reservations_user_id` на `reservations.user_id`
- `idx_reservations_book_id` на `reservations.book_id`
- `idx_fines_user_id` на `fines.user_id`
- `idx_fines_status` на `fines.status`

### Составные индексы:
- `idx_borrowings_user_status` на `(borrowings.user_id, borrowings.status)`
- `idx_borrowings_book_status` на `(borrowings.book_id, borrowings.status)`
- `idx_reservations_user_status` на `(reservations.user_id, reservations.status)`
- `idx_reservations_book_status` на `(reservations.book_id, reservations.status)`
