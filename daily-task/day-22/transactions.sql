CREATE DATABASE IF NOT EXISTS bank_transaction_db;
USE bank_transaction_db;

-- Accounts Table
CREATE TABLE IF NOT EXISTS accounts (
    account_id INT PRIMARY KEY,
    account_holder VARCHAR(50),
    balance DECIMAL(10,2)
) ENGINE=InnoDB;

-- Sample Records
INSERT IGNORE INTO accounts VALUES
(1, 'Varna', 10000.00),
(2, 'Priya', 5000.00),
(3, 'Karthik', 7000.00);

-- Check Initial Balances
SELECT * FROM accounts;

-- Transfer Rs.2000 from Varna to Priya

START TRANSACTION;

UPDATE accounts
SET balance = balance - 2000
WHERE account_id = 1;

UPDATE accounts
SET balance = balance + 2000
WHERE account_id = 2;

COMMIT;

-- Balance check after COMMIT
SELECT * FROM accounts;

-- Failed Bank Transfer
-- Transfer Rs.1000 from Priya to Karthik
-- Rollback cancels both updates

START TRANSACTION;

UPDATE accounts
SET balance = balance - 1000
WHERE account_id = 2;

UPDATE accounts
SET balance = balance + 1000
WHERE account_id = 3;

ROLLBACK;

-- Balance check after ROLLBACK
SELECT * FROM accounts;

-- 5. SAVEPOINT Example

START TRANSACTION;

UPDATE accounts
SET balance = balance - 500
WHERE account_id = 1;

SAVEPOINT transfer_point;

UPDATE accounts
SET balance = balance + 500
WHERE account_id = 2;

-- Undo changes made after SAVEPOINT
ROLLBACK TO transfer_point;

COMMIT;

-- Final Account Balances
SELECT * FROM accounts;