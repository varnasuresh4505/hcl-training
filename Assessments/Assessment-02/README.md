# Online Course Enrollment and Analytics Management System

## Assessment 2 – SQL Database Application Development

### Description
The Online Course Enrollment and Analytics Management System is a database application developed using MySQL to manage student details, course information, enrollment records, and payment information. The system helps retrieve student and course details, track enrollments, analyze course-wise registrations, and calculate revenue from successful payments.

### Technologies Used
- MySQL
- MySQL Workbench

### Database Name
`online_course_db`

### Tables Created
1. **Student** – Stores student details such as ID, name, department, email, and admission date.
2. **Course** – Stores course details such as course ID, course name, category, and course fee.
3. **Enrollment** – Stores student enrollment details and enrollment status.
4. **Payment** – Stores payment amount, payment date, and payment status.

### Features
1. Creates four tables with Primary Key and Foreign Key constraints.
2. Uses UNIQUE and CHECK constraints.
3. Inserts 10 student records.
4. Inserts 5 course records.
5. Inserts 15 enrollment records.
6. Inserts 15 payment records.
7. Retrieves students using WHERE.
8. Filters course fees using BETWEEN.
9. Retrieves students enrolled in multiple courses using INNER JOIN.
10. Displays all students using LEFT JOIN.
11. Generates course-wise enrollment reports using GROUP BY and COUNT().
12. Displays courses with more than three enrollments using HAVING.
13. Calculates total revenue using SUM().
14. Creates a VIEW to display student, course, enrollment, and payment details.
15. Creates an INDEX on the student_id column in the Enrollment table.
16. Demonstrates transactions using COMMIT and ROLLBACK.
17. Identifies students with pending or failed payments.