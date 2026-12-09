# Day 21 – Views, Indexing & Constraints

## Module
Module 5 – SQL & Relational Databases

## Topics Covered
- Primary Key (PK) and Foreign Key (FK)
- NOT NULL, UNIQUE, CHECK and DEFAULT constraints
- ON DELETE CASCADE, SET NULL and RESTRICT
- Composite Index
- Unique Index
- EXPLAIN command
- Views for reporting

## Hands-on Tasks

### 1. Customer Constraints
- Added NOT NULL constraint to customer_name.
- Added UNIQUE constraint to customer_name.
- Tested invalid NULL and duplicate values.

### 2. Product Constraints
- Added NOT NULL constraint to price.
- Added CHECK constraint to ensure price is greater than zero.
- Tested invalid NULL and negative prices.

### 3. DEFAULT Constraint
- Set the default city as Coimbatore.
- Inserted a customer without specifying the city.
- Verified that the default value was applied.

### 4. Foreign Key Constraint
- Tested inserting a product with a non-existing category ID.
- Verified that the foreign key prevents invalid references.

### 5. Cascading Operations
Created separate test tables to understand:
- **ON DELETE CASCADE:** Automatically deletes related child records.
- **ON DELETE SET NULL:** Sets the child foreign key value to NULL.
- **ON DELETE RESTRICT:** Prevents deleting a parent record when related child records exist.

### 6. Indexing and EXPLAIN
- Created a composite index on customer_id and order_date in the orders table.
- Used EXPLAIN before and after creating the index.
- Used SHOW INDEX to view the indexes.

### 7. Unique Index
- Created a unique index on category_name.
- Tested inserting a duplicate category name.

### 8. Reporting View
- Created a view named customer_order_report.
- Displayed customer details and their total order counts using LEFT JOIN, COUNT and GROUP BY.

## Key Learnings
- Constraints maintain data accuracy and integrity.
- Foreign keys maintain relationships between tables.
- Cascading actions control what happens to related records during deletion.
- Indexes help improve data retrieval performance.
- EXPLAIN helps understand query execution plans.
- Views simplify reporting and can restrict access to selected columns.
