CREATE DATABASE IF NOT EXISTS smart_expense_analyzer;
USE smart_expense_analyzer;

CREATE TABLE IF NOT EXISTS expenses (
    id INT PRIMARY KEY,
    description VARCHAR(255) NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    expense_date DATE NOT NULL,
    category VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS monthly_budgets (
    budget_month CHAR(7) PRIMARY KEY,
    amount DECIMAL(12,2) NOT NULL
);
