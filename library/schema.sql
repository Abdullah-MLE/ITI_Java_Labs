CREATE DATABASE IF NOT EXISTS library_basic;
USE library_basic;

CREATE TABLE IF NOT EXISTS item_types (
    type         VARCHAR(10) PRIMARY KEY,
    loan_days    INT NOT NULL,
    fine_per_day INT NOT NULL
);

INSERT IGNORE INTO item_types (type, loan_days, fine_per_day) VALUES
    ('BOOK', 14, 2),
    ('MAGAZINE', 7, 1),
    ('DVD', 3, 5);

CREATE TABLE IF NOT EXISTS users (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(30) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    name     VARCHAR(100) NOT NULL,
    phone    VARCHAR(15) NOT NULL UNIQUE,
    role     VARCHAR(10) NOT NULL,
    active   BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS items (
    id     INT AUTO_INCREMENT PRIMARY KEY,
    type   VARCHAR(10) NOT NULL,
    title  VARCHAR(200) NOT NULL,
    copies INT NOT NULL,
    FOREIGN KEY (type) REFERENCES item_types(type)
);

CREATE TABLE IF NOT EXISTS loans (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    item_id     INT NOT NULL,
    customer_id INT NOT NULL,
    borrow_date DATE NOT NULL,
    due_date    DATE NOT NULL,
    return_date DATE NULL,
    fine        INT NOT NULL DEFAULT 0,
    FOREIGN KEY (item_id) REFERENCES items(id),
    FOREIGN KEY (customer_id) REFERENCES users(id)
);

CREATE USER IF NOT EXISTS 'library_user'@'localhost' IDENTIFIED BY 'Library123';
GRANT ALL PRIVILEGES ON library_basic.* TO 'library_user'@'localhost';
