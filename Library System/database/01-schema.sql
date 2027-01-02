
USE LibrarySystem;

CREATE TABLE IF NOT EXISTS users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(15) NOT NULL UNIQUE,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL,
    role ENUM('ADMIN', 'LIBRARIAN', 'CUSTOMER') NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS item_types (
    type_id INT AUTO_INCREMENT PRIMARY KEY,
    type_name ENUM('BOOK', 'MAGAZINE', 'DVD') NOT NULL UNIQUE,
    loan_period_days INT NOT NULL,
    daily_fine INT DEFAULT 0 NOT NULL
);

-- INSERT INTO item_types (type_name, loan_period_days, daily_fine)
-- VALUES
--     ('BOOK', 14, 2.00),
--     ('MAGAZINE', 7, 1.00),
--     ('DVD', 3, 5.00);


CREATE TABLE IF NOT EXISTS items (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    type_id INT NOT NULL,
    total_copies INT NOT NULL CHECK (total_copies > 0),


    CONSTRAINT fk_items_item_types
        FOREIGN KEY (type_id)
        REFERENCES item_types(type_id)
);


CREATE TABLE IF NOT EXISTS loans (
    loan_id INT AUTO_INCREMENT PRIMARY KEY,

    user_id INT NOT NULL,
    item_id INT NOT NULL,

    borrow_date DATE NOT NULL,
    due_date DATE NOT NULL,
    return_date DATE,

    fine_amount INT NOT NULL DEFAULT 0,

    CONSTRAINT fk_loans_users
        FOREIGN KEY (user_id)
        REFERENCES users(user_id),

    CONSTRAINT fk_loans_items
        FOREIGN KEY (item_id)
        REFERENCES items(item_id),

    CONSTRAINT chk_fine_amount
        CHECK (fine_amount >= 0)
);


