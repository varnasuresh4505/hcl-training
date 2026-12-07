CREATE DATABASE IF NOT EXISTS employee_db;
USE employee_db;

CREATE TABLE IF NOT EXISTS departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(50),
    salary DECIMAL(10,2),
    joining_date DATE,
    department_id INT,
    FOREIGN KEY (department_id)
        REFERENCES departments(department_id)
);

INSERT IGNORE INTO departments VALUES
(1, 'IT'),
(2, 'HR'),
(3, 'Finance');

INSERT IGNORE INTO employees VALUES
(101, 'Arun', 35000, '2024-01-10', 1),
(102, 'Bala', 42000, '2023-05-15', 2),
(103, 'Anu', 50000, '2022-08-20', 1),
(104, 'Kumar', 30000, '2024-03-12', 3),
(105, 'Abi', 45000, '2023-11-01', 2);

SELECT * FROM departments;
SELECT * FROM employees;

SELECT * FROM employees WHERE salary > 35000;
SELECT * FROM employees WHERE department_id = 1;

SELECT * FROM employees WHERE department_id IN (1, 2);
SELECT * FROM employees WHERE salary BETWEEN 30000 AND 45000;
SELECT * FROM employees WHERE employee_name LIKE 'A%';

SELECT * FROM employees ORDER BY salary DESC;
SELECT * FROM employees ORDER BY employee_name ASC;
SELECT * FROM employees ORDER BY salary DESC LIMIT 3;

UPDATE employees
SET salary = 40000
WHERE employee_id = 101;

UPDATE employees
SET department_id = 1
WHERE employee_id = 102;

SELECT * FROM employees;

DELETE FROM employees
WHERE employee_id = 104;

SELECT * FROM employees;

START TRANSACTION;

UPDATE employees
SET salary = 50000
WHERE employee_id = 101;

SELECT * FROM employees WHERE employee_id = 101;

ROLLBACK;

SELECT * FROM employees WHERE employee_id = 101;

START TRANSACTION;

UPDATE employees
SET salary = 45000
WHERE employee_id = 101;

COMMIT;

SELECT * FROM employees WHERE employee_id = 101;
