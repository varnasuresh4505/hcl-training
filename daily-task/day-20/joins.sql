CREATE DATABASE IF NOT EXISTS ecommerce_db;
USE ecommerce_db;

CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    city VARCHAR(50)
);

CREATE TABLE categories (
    category_id INT PRIMARY KEY,
    category_name VARCHAR(100)
);

CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    category_id INT,
    price DECIMAL(10,2),
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    customer_id INT,
    order_date DATE,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

CREATE TABLE order_items (
    item_id INT PRIMARY KEY,
    order_id INT,
    product_id INT,
    quantity INT,
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (product_id) REFERENCES products(product_id)
);

CREATE TABLE suppliers (
    supplier_id INT PRIMARY KEY,
    supplier_name VARCHAR(100)
);

CREATE TABLE product_suppliers (
    product_id INT,
    supplier_id INT,
    PRIMARY KEY (product_id, supplier_id),
    FOREIGN KEY (product_id) REFERENCES products(product_id),
    FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id)
);

CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100),
    manager_id INT
);

INSERT INTO customers VALUES
(1, 'Arun', 'Chennai'),
(2, 'Priya', 'Coimbatore'),
(3, 'Kumar', 'Salem'),
(4, 'Divya', 'Erode'),
(5, 'Rahul', 'Bangalore');

INSERT INTO categories VALUES
(1, 'Electronics'),
(2, 'Clothing'),
(3, 'Books'),
(4, 'Furniture');

INSERT INTO products VALUES
(1, 'Laptop', 1, 50000),
(2, 'Mobile', 1, 20000),
(3, 'Shirt', 2, 1000),
(4, 'Jeans', 2, 1500),
(5, 'Java Book', 3, 500),
(6, 'Table', 4, 5000),
(7, 'Keyboard', 1, 2000);

INSERT INTO orders VALUES
(101, 1, '2026-12-01'),
(102, 2, '2026-12-02'),
(103, 1, '2026-12-03'),
(104, 3, '2026-12-04'),
(105, 5, '2026-12-05');

INSERT INTO order_items VALUES
(1, 101, 1, 1),
(2, 101, 2, 2),
(3, 102, 3, 2),
(4, 102, 5, 1),
(5, 103, 2, 1),
(6, 104, 4, 2),
(7, 105, 1, 1);

INSERT INTO suppliers VALUES
(1, 'ABC Suppliers'),
(2, 'XYZ Traders'),
(3, 'Global Products'),
(4, 'New Star Suppliers');

INSERT INTO product_suppliers VALUES
(1, 1),
(2, 1),
(3, 2),
(4, 2),
(5, 3),
(6, 3);

INSERT INTO employees VALUES
(1, 'Manager John', NULL),
(2, 'Arun', 1),
(3, 'Priya', 1),
(4, 'Kumar', 2);

--INNER JOIN
--Display customers and their orders

SELECT c.customer_name, o.order_id, o.order_date FROM customers c
INNER JOIN orders o
ON c.customer_id = o.customer_id;

--LEFT JOIN
--Display all customers and their orders

SELECT c.customer_name, o.order_id FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id;

--LEFT JOIN + IS NULL
--Find customers who have never placed an order

SELECT c.customer_id, c.customer_name FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;

--RIGHT JOIN
--Display all orders with customer details

SELECT o.order_id, o.order_date, c.customer_name FROM customers c
RIGHT JOIN orders o
ON c.customer_id = o.customer_id;

--INNER JOIN
--Display products with their category names

SELECT p.product_name, c.category_name, p.price FROM products p
INNER JOIN categories c
ON p.category_id = c.category_id;

--GROUP BY + SUM
--Calculate total revenue for each category

SELECT c.category_name, SUM(p.price * oi.quantity) AS total_revenue FROM categories c
INNER JOIN products p
ON c.category_id = p.category_id
INNER JOIN order_items oi
ON p.product_id = oi.product_id
GROUP BY c.category_id, c.category_name;

--GROUP BY + HAVING + AVG
--Find categories with average order value above 10000

SELECT c.category_name, AVG(p.price * oi.quantity) AS average_order_value FROM categories c
INNER JOIN products p
ON c.category_id = p.category_id
INNER JOIN order_items oi
ON p.product_id = oi.product_id
GROUP BY c.category_id, c.category_name
HAVING AVG(p.price * oi.quantity) > 10000;

--GROUP BY + COUNT
--Count the number of orders placed by each customer

SELECT c.customer_name, COUNT(o.order_id) AS total_orders FROM customers c
LEFT JOIN orders o
ON c.customer_id = o.customer_id
GROUP BY c.customer_id, c.customer_name;

--SELF JOIN
--Display employee and manager names

SELECT e.employee_name AS employee, m.employee_name AS manager FROM employees e
LEFT JOIN employees m
ON e.manager_id = m.employee_id;

--FULL OUTER JOIN EMULATION
--Display all products and suppliers, including unmatched records

SELECT p.product_name, s.supplier_name FROM products p
LEFT JOIN product_suppliers ps
ON p.product_id = ps.product_id
LEFT JOIN suppliers s
ON ps.supplier_id = s.supplier_id
UNION
SELECT p.product_name, s.supplier_name FROM suppliers s
LEFT JOIN product_suppliers ps
ON s.supplier_id = ps.supplier_id
LEFT JOIN products p
ON ps.product_id = p.product_id;

