# Для активации сервера
mvn -f C:\library-management-system\pom.xml spring-boot:run -Dspring-boot.run.arguments="--server.port=8080" 


# Система управления библиотекой

## Описание проекта

**Тема:** Система управления библиотекой с REST API

**Функциональность:**
- CRUD операции для 8+ связанных таблиц
- Авторизация и регистрация пользователей
- 3 роли пользователей с разным функционалом
- REST API для всех операций с БД
- Валидация данных
- Веб-интерфейс для управления

## Структура базы данных

### Таблицы (8 основных):
1. **users** - Пользователи системы
2. **authors** - Авторы книг
3. **publishers** - Издательства
4. **categories** - Категории книг
5. **books** - Книги
6. **borrowings** - Выдачи книг
7. **reservations** - Резервирования книг
8. **fines** - Штрафы

### Связи между таблицами:
- books → authors (Many-to-One)
- books → publishers (Many-to-One)
- books → categories (Many-to-One)
- borrowings → users (Many-to-One)
- borrowings → books (Many-to-One)
- reservations → users (Many-to-One)
- reservations → books (Many-to-One)
- fines → users (Many-to-One)
- fines → borrowings (Many-to-One)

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

### Требования:
- Java 17+
- Maven 3.6+

### Быстрый запуск:

#### Windows:
```cmd
# Запуск через batch файл
start.bat
```
### Ручной запуск:

```bash
git clone <repository-url>
cd library-management-system

mvn clean install

mvn spring-boot:run
```

### Доступ к приложению:
- **Веб-интерфейс:** http://localhost:8080
- **H2 Console:** http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:librarydb`
  - Username: `sa`
  - Password: `password`

### Тестовые пользователи:
- **Администратор:** admin / password123
- **Библиотекарь:** librarian1 / password123  
- **Читатель 1:** reader1 / password123
- **Читатель 2:** reader2 / password123

## API Endpoints

### Аутентификация
- `POST /api/auth/login` - Вход в систему
- `POST /api/auth/register` - Регистрация

### Пользователи
- `GET /api/users` - Список пользователей
- `GET /api/users/{id}` - Получить пользователя
- `POST /api/users` - Создать пользователя
- `PUT /api/users/{id}` - Обновить пользователя
- `DELETE /api/users/{id}` - Удалить пользователя

### Книги
- `GET /api/books` - Список книг
- `GET /api/books/{id}` - Получить книгу
- `POST /api/books` - Создать книгу
- `PUT /api/books/{id}` - Обновить книгу
- `DELETE /api/books/{id}` - Удалить книгу
- `GET /api/books/search?searchTerm=...` - Поиск книг

### Авторы
- `GET /api/authors` - Список авторов
- `GET /api/authors/{id}` - Получить автора
- `POST /api/authors` - Создать автора
- `PUT /api/authors/{id}` - Обновить автора
- `DELETE /api/authors/{id}` - Удалить автора

### Издательства
- `GET /api/publishers` - Список издательств
- `GET /api/publishers/{id}` - Получить издательство
- `POST /api/publishers` - Создать издательство
- `PUT /api/publishers/{id}` - Обновить издательство
- `DELETE /api/publishers/{id}` - Удалить издательство

### Категории
- `GET /api/categories` - Список категорий
- `GET /api/categories/{id}` - Получить категорию
- `POST /api/categories` - Создать категорию
- `PUT /api/categories/{id}` - Обновить категорию
- `DELETE /api/categories/{id}` - Удалить категорию

### Выдачи книг
- `GET /api/borrowings` - Список выдач
- `GET /api/borrowings/{id}` - Получить выдачу
- `POST /api/borrowings` - Создать выдачу
- `PUT /api/borrowings/{id}` - Обновить выдачу
- `DELETE /api/borrowings/{id}` - Удалить выдачу
- `POST /api/borrowings/{id}/return` - Возврат книги

## Тестовые данные

При запуске приложения автоматически загружаются тестовые данные:
- 4 пользователя (admin, librarian1, reader1, reader2)
- 8 категорий книг
- 5 издательств
- 8 авторов
- 10 книг
- Примеры выдач, резервирований и штрафов

## Пароли по умолчанию

Все тестовые пользователи имеют пароль: `password123`

## Валидация данных

- Обязательные поля помечены аннотацией `@NotBlank`
- Ограничения длины строк с помощью `@Size`
- Валидация email с помощью `@Email`
- Проверка положительных чисел с помощью `@Positive`
- Уникальность username и email
- Уникальность ISBN для книг
- Уникальность названий категорий

## Особенности реализации

1. **JWT аутентификация** - безопасная работа с API
2. **Ролевая модель доступа** - разные права для разных ролей
3. **Валидация на всех уровнях** - от модели до контроллера
4. **RESTful API** - стандартизированные endpoints
5. **Адаптивный веб-интерфейс** - работает на всех устройствах
6. **Автоматическое управление копиями** - при выдаче/возврате книг
7. **Система штрафов** - автоматический расчет за просрочки
# library
