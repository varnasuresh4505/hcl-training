
## Topic
SQL & Relational Databases – CRUD Operations

## Objective
To understand and practise SQL commands for creating, inserting, retrieving, updating, and deleting records in a relational database.

## Tools Used
- MySQL
- MySQL Workbench

## Database Details
**Database Name:** `employee_db`

### Tables Created

**1. departments**
- department_id – INT (Primary Key)
- department_name – VARCHAR(50)

**2. employees**
- employee_id – INT (Primary Key)
- employee_name – VARCHAR(50)
- salary – DECIMAL(10,2)
- joining_date – DATE
- department_id – INT (Foreign Key)

## Concepts Practised

1. **CREATE** – Created the database and tables.
2. **INSERT** – Inserted department and employee records.
3. **SELECT** – Retrieved records from tables.
4. **WHERE** – Filtered records using conditions.
5. **IN** – Selected records matching multiple values.
6. **BETWEEN** – Filtered records within a range.
7. **LIKE** – Searched employee names using patterns.
8. **ORDER BY** – Sorted records in ascending and descending order.
9. **LIMIT** – Restricted the number of returned records.
10. **UPDATE** – Modified employee details.
11. **DELETE** – Removed an employee record.
12. **START TRANSACTION** – Started a database transaction.
13. **COMMIT** – Permanently saved transaction changes.
14. **ROLLBACK** – Reverted transaction changes.

## CRUD Operations

| Operation | SQL Command | Purpose |
|---|---|---|
| Create | INSERT | Add new records |
| Read | SELECT | Retrieve records |
| Update | UPDATE | Modify existing records |
| Delete | DELETE | Remove records |

## Files Included

- `employee-department.sql` – SQL script containing database creation, table creation, sample records, filtering, sorting, CRUD operations, and transaction examples.
- `README.md` – Documentation of the Day 19 task.

## Learning Outcome

Practised SQL CRUD operations, filtering and sorting records, and transaction handling using COMMIT and ROLLBACK in MySQL.