CREATE DATABASE IF NOT EXISTS smart_expense_db;
USE smart_expense_db;

CREATE TABLE IF NOT EXISTS expenses (
    id INT PRIMARY KEY,
    description VARCHAR(255) NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    expense_date DATE NOT NULL,
    category VARCHAR(100) NOT NULL
);
