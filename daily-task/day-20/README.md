
## Concepts Covered

### SQL Joins
- INNER JOIN
- LEFT JOIN
- RIGHT JOIN
- FULL OUTER JOIN (emulated using UNION in MySQL)
- SELF JOIN

### Aggregate Functions
- COUNT()
- SUM()
- AVG()

### Grouping and Filtering
- GROUP BY
- HAVING
- Difference between WHERE and HAVING
- COUNT(*) vs COUNT(column)

## Tasks

Created an e-commerce sample database and practised 10 SQL reporting queries.

The queries cover:
1. Displaying customers and their orders using INNER JOIN.
2. Displaying all customers using LEFT JOIN.
3. Finding customers without orders using LEFT JOIN and IS NULL.
4. Displaying orders with customer details using RIGHT JOIN.
5. Displaying products with category details.
6. Calculating total revenue per category using SUM() and GROUP BY.
7. Finding categories with average order value above a specified amount using AVG() and HAVING.
8. Counting orders placed by each customer.
9. Displaying employee-manager relationships using SELF JOIN.
10. Displaying products and suppliers, including unmatched records, using UNION.

## Key Learnings

- Understood how to retrieve related data from multiple tables using JOINs.
- Learned how to identify unmatched records using LEFT JOIN and IS NULL.
- Understood how to emulate FULL OUTER JOIN in MySQL using UNION.
- Learned how to combine multiple tables for business reporting.
- Practised GROUP BY and HAVING for grouped data analysis.
- Used COUNT(), SUM() and AVG() for reporting and calculations.
- Understood how to avoid duplicate records when joining tables.