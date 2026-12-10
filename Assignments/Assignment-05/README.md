
# Assignment 5 - SQL and Database

## Project: Student Course Management System

### Objective
To understand relational database design and implement SQL operations using MySQL.

## 1. Database Design

Created three tables:

- Student
- Course
- Enrollment

Primary keys and foreign keys were used to establish relationships between tables.

## 2. Data Insertion

- Inserted 10 student records.
- Inserted 5 course records.
- Inserted 12 enrollment records.

## 3. SQL Queries

Implemented the following SQL operations:

- WHERE
- IN
- BETWEEN
- LIKE
- INNER JOIN
- LEFT JOIN
- GROUP BY
- HAVING
- COUNT()
- AVG()

## 4. Normalization

Normalization is the process of organizing data into tables to reduce data redundancy and improve data consistency.

### First Normal Form (1NF)
Each column contains atomic (single) values, and each record is uniquely identified by a primary key.

### Second Normal Form (2NF)
The tables satisfy 1NF, and non-key attributes depend on the entire primary key.

### Third Normal Form (3NF)
The tables satisfy 2NF, and non-key attributes do not depend on other non-key attributes.

In this database:
- Student details are stored in the Student table.
- Course details are stored in the Course table.
- Enrollment details are stored in the Enrollment table.

This avoids unnecessary duplication of student and course information.

## 5. Transaction Management

A transaction is a group of SQL operations executed as a single unit.

### COMMIT
COMMIT permanently saves the changes made during a transaction.

Example: Inserted Rahul into the TestStudent table and committed the transaction.

### ROLLBACK
ROLLBACK cancels uncommitted changes made during a transaction.

Example: Inserted Vijay into the TestStudent table and rolled back the transaction. Therefore, Vijay's record was not saved.

## 6. Technologies Used

- MySQL
- MySQL Workbench
- SQL
