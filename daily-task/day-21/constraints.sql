USE ecommerce_db;

-- CUSTOMER CONSTRAINTS

ALTER TABLE customers
MODIFY customer_name VARCHAR(100) NOT NULL;

ALTER TABLE customers
ADD CONSTRAINT unique_customer_name UNIQUE (customer_name);

-- Test NOT NULL (Expected Error)
INSERT INTO customers VALUES
(6, NULL, 'Chennai');

-- Test UNIQUE (Expected Error)
INSERT INTO customers VALUES
(6, 'Arun', 'Madurai');

-- PRODUCT CONSTRAINTS

ALTER TABLE products
MODIFY price DECIMAL(10,2) NOT NULL;

ALTER TABLE products
ADD CONSTRAINT check_product_price CHECK (price > 0);

-- Test CHECK (Expected Error)
INSERT INTO products VALUES
(8, 'Mouse', 1, -500);

-- Test NOT NULL (Expected Error)
INSERT INTO products VALUES
(8, 'Mouse', 1, NULL);

-- DEFAULT CONSTRAINT

ALTER TABLE customers
ALTER city SET DEFAULT 'Coimbatore';

-- Test DEFAULT
INSERT INTO customers (customer_id, customer_name)
VALUES (6, 'Suresh');

SELECT * FROM customers;

-- FOREIGN KEY CONSTRAINT

-- Error expected
INSERT INTO products VALUES
(8, 'Mouse', 99, 500);

-- SEPARATE TEST CUSTOMERS

CREATE TABLE customer_delete_test (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(50)
);

INSERT INTO customer_delete_test VALUES
(101, 'Test Cascade'),
(102, 'Test Set Null'),
(103, 'Test Restrict');

-- ON DELETE CASCADE

CREATE TABLE cascade_test (
    test_id INT PRIMARY KEY,
    customer_id INT,
    FOREIGN KEY (customer_id)
    REFERENCES customer_delete_test(customer_id)
    ON DELETE CASCADE
);

INSERT INTO cascade_test VALUES (1, 101);

DELETE FROM customer_delete_test
WHERE customer_id = 101;

-- Child record should also be deleted
SELECT * FROM cascade_test;

-- ON DELETE SET NULL

CREATE TABLE setnull_test (
    test_id INT PRIMARY KEY,
    customer_id INT NULL,
    FOREIGN KEY (customer_id)
    REFERENCES customer_delete_test(customer_id)
    ON DELETE SET NULL
);

INSERT INTO setnull_test VALUES (1, 102);

DELETE FROM customer_delete_test
WHERE customer_id = 102;

-- customer_id should become NULL
SELECT * FROM setnull_test;

-- ON DELETE RESTRICT

CREATE TABLE restrict_test (
    test_id INT PRIMARY KEY,
    customer_id INT,
    FOREIGN KEY (customer_id)
    REFERENCES customer_delete_test(customer_id)
    ON DELETE RESTRICT
);

INSERT INTO restrict_test VALUES (1, 103);

-- Error expected
DELETE FROM customer_delete_test
WHERE customer_id = 103;

-- Delete child first
DELETE FROM restrict_test WHERE test_id = 1;

-- Now parent can be deleted
DELETE FROM customer_delete_test
WHERE customer_id = 103;

-- COMPOSITE INDEX AND EXPLAIN

-- Before creating index
EXPLAIN
SELECT *
FROM orders
WHERE customer_id = 1
AND order_date >= '2026-12-01';

-- Create composite index
CREATE INDEX idx_customer_order_date
ON orders(customer_id, order_date);

-- After creating index
EXPLAIN
SELECT *
FROM orders
WHERE customer_id = 1
AND order_date >= '2026-12-01';

-- Display indexes
SHOW INDEX FROM orders;

-- UNIQUE INDEX

CREATE UNIQUE INDEX idx_category_name
ON categories(category_name);

-- Error expected
INSERT INTO categories VALUES
(5, 'Electronics');

-- REPORTING VIEW

CREATE OR REPLACE VIEW customer_order_report AS
SELECT
    c.customer_id,
    c.customer_name,
    c.city,
    COUNT(o.order_id) AS total_orders
FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY
    c.customer_id,
    c.customer_name,
    c.city;

-- Display reporting view
SELECT * FROM customer_order_report;

-- FINAL CHECK

SELECT * FROM customers;
SELECT * FROM products;
SELECT * FROM categories;
SELECT * FROM orders;
SELECT * FROM cascade_test;
SELECT * FROM setnull_test;
SELECT * FROM customer_order_report;
