-- Database initialization script for library management system

-- Insert categories
INSERT INTO categories (name, description, created_at, updated_at) VALUES
('Fiction', 'Novels, stories, tales', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Science', 'Textbooks, scientific works, research', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Technical', 'Programming, engineering books', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('History', 'Historical books and memoirs', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Philosophy', 'Philosophical works and essays', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Children', 'Books for children and teenagers', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Medicine', 'Medical literature', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Art', 'Books about art and culture', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Insert publishers
INSERT INTO publishers (name, address, phone, email, website, founded_year, description, created_at, updated_at) VALUES
('Eksmo', 'Moscow, Zorge str, 1', '+7 (495) 411-68-86', 'info@eksmo.ru', 'https://eksmo.ru', 1991, 'Largest Russian publisher', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('AST', 'Moscow, Pravdy str, 15', '+7 (495) 221-77-66', 'info@ast.ru', 'https://ast.ru', 1990, 'AST Publishing Group', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Piter', 'St. Petersburg, Bolshaya Morskaya str, 6', '+7 (812) 703-73-73', 'info@piter.com', 'https://piter.com', 1991, 'Technical literature publisher', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Mann, Ivanov and Ferber', 'Moscow, Bolshaya Polyanka str, 2/10', '+7 (495) 120-07-04', 'info@mann-ivanov-ferber.ru', 'https://mann-ivanov-ferber.ru', 2005, 'Business literature publisher', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Alpina Publisher', 'Moscow, 4th Tverskaya-Yamskaya str, 2/11', '+7 (495) 980-80-32', 'info@alpina.ru', 'https://alpinabook.ru', 1998, 'Popular science literature publisher', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Insert authors
INSERT INTO authors (first_name, last_name, middle_name, birth_date, death_date, biography, nationality, created_at, updated_at) VALUES
('Alexander', 'Pushkin', 'Sergeevich', '1799-06-06', '1837-02-10', 'Great Russian poet, playwright and prose writer', 'Russian', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Leo', 'Tolstoy', 'Nikolaevich', '1828-09-09', '1910-11-20', 'Russian writer and thinker', 'Russian', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Fyodor', 'Dostoevsky', 'Mikhailovich', '1821-11-11', '1881-02-09', 'Russian writer, thinker, philosopher', 'Russian', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Anton', 'Chekhov', 'Pavlovich', '1860-01-29', '1904-07-15', 'Russian writer, prose writer, playwright', 'Russian', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Ivan', 'Turgenev', 'Sergeevich', '1818-11-09', '1883-09-03', 'Russian realist writer, poet, publicist', 'Russian', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Mark', 'Manson', NULL, '1984-03-09', NULL, 'American blogger and self-development author', 'American', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Robert', 'Kiyosaki', NULL, '1947-04-08', NULL, 'American entrepreneur, investor, writer', 'American', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Dale', 'Carnegie', NULL, '1888-11-24', '1955-11-01', 'American writer, lecturer, educational psychologist', 'American', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Insert users
INSERT INTO users (username, email, password, first_name, last_name, phone_number, address, role, is_active, created_at, updated_at) VALUES
('admin', 'admin@library.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Admin', 'System', '+7 (495) 123-45-67', 'Moscow, Example str, 1', 'ADMIN', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('librarian1', 'librarian1@library.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Anna', 'Petrova', '+7 (495) 234-56-78', 'Moscow, Library str, 2', 'LIBRARIAN', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('reader1', 'reader1@library.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Ivan', 'Ivanov', '+7 (495) 345-67-89', 'Moscow, Reader str, 3', 'READER', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('reader2', 'reader2@library.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'Maria', 'Sidorova', '+7 (495) 456-78-90', 'Moscow, Book str, 4', 'READER', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Insert books
INSERT INTO books (title, isbn, description, author_id, publisher_id, category_id, publication_date, page_count, language, price, total_copies, available_copies, created_at, updated_at) VALUES
('Eugene Onegin', '978-5-17-123456-7', 'Novel in verse by Alexander Pushkin', 1, 1, 1, '1833-01-01', 352, 'Russian', 450.00, 5, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('War and Peace', '978-5-17-123457-4', 'Novel-epic by Leo Tolstoy', 2, 1, 1, '1869-01-01', 1274, 'Russian', 1200.00, 3, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Crime and Punishment', '978-5-17-123458-1', 'Novel by Fyodor Dostoevsky', 3, 1, 1, '1866-01-01', 671, 'Russian', 650.00, 4, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('The Cherry Orchard', '978-5-17-123459-8', 'Play by Anton Chekhov', 4, 1, 1, '1904-01-01', 128, 'Russian', 300.00, 6, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Fathers and Sons', '978-5-17-123460-4', 'Novel by Ivan Turgenev', 5, 1, 1, '1862-01-01', 256, 'Russian', 400.00, 3, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('The Subtle Art of Not Giving a F*ck', '978-5-00146-123-4', 'Paradoxical way to live happily', 6, 4, 2, '2016-01-01', 224, 'Russian', 350.00, 2, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Rich Dad Poor Dad', '978-5-00146-124-1', 'What the rich teach their kids', 7, 4, 2, '1997-01-01', 352, 'Russian', 450.00, 3, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('How to Win Friends and Influence People', '978-5-00146-125-8', 'Classic business literature', 8, 4, 2, '1936-01-01', 320, 'Russian', 400.00, 4, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Java. Complete Reference', '978-5-8459-1234-5', 'Java programming reference', 6, 3, 3, '2020-01-01', 1488, 'Russian', 2500.00, 2, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Spring in Action', '978-5-8459-1235-2', 'Spring Framework guide', 6, 3, 3, '2021-01-01', 512, 'Russian', 1800.00, 3, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Insert borrowings
INSERT INTO borrowings (user_id, book_id, borrow_date, due_date, return_date, status, fine_amount, notes, created_at, updated_at) VALUES
(3, 1, '2024-01-15', '2024-01-29', NULL, 'ACTIVE', 0.00, 'Borrowing for reading', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 2, '2024-01-10', '2024-01-24', '2024-01-20', 'RETURNED', 0.00, 'Book returned on time', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 3, '2024-01-20', '2024-02-03', NULL, 'ACTIVE', 0.00, 'Borrowing for study', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 6, '2024-01-05', '2024-01-19', NULL, 'OVERDUE', 50.00, 'Overdue by 5 days', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Insert reservations
INSERT INTO reservations (user_id, book_id, reservation_date, expiry_date, status, notes, created_at, updated_at) VALUES
(3, 4, '2024-01-25', '2024-02-01', 'ACTIVE', 'Reservation for reading', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 5, '2024-01-22', '2024-01-29', 'FULFILLED', 'Reservation fulfilled', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Insert fines
INSERT INTO fines (user_id, borrowing_id, amount, reason, status, due_date, notes, created_at, updated_at) VALUES
(4, 4, 50.00, 'Late book return', 'UNPAID', '2024-02-10', 'Fine for 5 days overdue', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);