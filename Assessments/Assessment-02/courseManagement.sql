DROP DATABASE IF EXISTS online_course_db;
CREATE DATABASE online_course_db;
USE online_course_db;

-- 1.STUDENT TABLE
CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE,
    admission_date DATE
);

-- COURSE TABLE
CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    category VARCHAR(50),
    course_fee DECIMAL(10,2) CHECK (course_fee >= 0)
);

-- ENROLLMENT TABLE
CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT,
    course_id INT,
    enrollment_date DATE,
    status VARCHAR(20) CHECK (status IN ('Active', 'Completed', 'Cancelled')),
    FOREIGN KEY (student_id) REFERENCES Student(student_id),
    FOREIGN KEY (course_id) REFERENCES Course(course_id)
);

-- PAYMENT TABLE
CREATE TABLE Payment (
    payment_id INT PRIMARY KEY,
    enrollment_id INT,
    amount DECIMAL(10,2) CHECK (amount >= 0),
    payment_date DATE,
    payment_status VARCHAR(20)
        CHECK (payment_status IN ('Successful', 'Pending', 'Failed')),
    FOREIGN KEY (enrollment_id) REFERENCES Enrollment(enrollment_id)
);

-- 2.STUDENT RECORDS
INSERT INTO Student VALUES
(101, 'Arun', 'CSE', 'arun@gmail.com', '2024-06-10'),
(102, 'Priya', 'IT', 'priya@gmail.com', '2024-06-12'),
(103, 'Karthik', 'ECE', 'karthik@gmail.com', '2024-06-15'),
(104, 'Divya', 'CSE', 'divya@gmail.com', '2024-06-18'),
(105, 'Rahul', 'IT', 'rahul@gmail.com', '2024-06-20'),
(106, 'Sneha', 'EEE', 'sneha@gmail.com', '2024-06-22'),
(107, 'Vijay', 'CSE', 'vijay@gmail.com', '2024-06-25'),
(108, 'Meena', 'ECE', 'meena@gmail.com', '2024-06-28'),
(109, 'Ajay', 'IT', 'ajay@gmail.com', '2024-07-01'),
(110, 'Nisha', 'EEE', 'nisha@gmail.com', '2024-07-05');

-- COURSE RECORDS
INSERT INTO Course VALUES
(201, 'Java Programming', 'Programming', 15000.00),
(202, 'Python Programming', 'Programming', 12000.00),
(203, 'Database Management', 'Database', 8000.00),
(204, 'Web Development', 'Development', 18000.00),
(205, 'Data Analytics', 'Analytics', 22000.00);

-- ENROLLMENT RECORDS
INSERT INTO Enrollment VALUES
(301, 101, 201, '2025-01-10', 'Completed'),
(302, 101, 202, '2025-01-12', 'Active'),
(303, 102, 201, '2025-01-15', 'Completed'),
(304, 102, 203, '2025-01-18', 'Active'),
(305, 103, 201, '2025-02-01', 'Completed'),
(306, 103, 204, '2025-02-05', 'Active'),
(307, 104, 201, '2025-02-10', 'Completed'),
(308, 104, 205, '2025-02-12', 'Active'),
(309, 105, 201, '2025-02-15', 'Completed'),
(310, 105, 202, '2025-02-18', 'Active'),
(311, 106, 202, '2025-03-01', 'Completed'),
(312, 107, 202, '2025-03-05', 'Active'),
(313, 108, 202, '2025-03-10', 'Completed'),
(314, 108, 203, '2025-03-12', 'Active'),
(315, 108, 204, '2025-03-15', 'Active');

-- PAYMENT RECORDS
INSERT INTO Payment VALUES
(401, 301, 15000.00, '2025-01-10', 'Successful'),
(402, 302, 12000.00, '2025-01-12', 'Pending'),
(403, 303, 15000.00, '2025-01-15', 'Successful'),
(404, 304, 8000.00, '2025-01-18', 'Successful'),
(405, 305, 15000.00, '2025-02-01', 'Successful'),
(406, 306, 18000.00, '2025-02-05', 'Failed'),
(407, 307, 15000.00, '2025-02-10', 'Successful'),
(408, 308, 22000.00, '2025-02-12', 'Pending'),
(409, 309, 15000.00, '2025-02-15', 'Successful'),
(410, 310, 12000.00, '2025-02-18', 'Successful'),
(411, 311, 12000.00, '2025-03-01', 'Successful'),
(412, 312, 12000.00, '2025-03-05', 'Pending'),
(413, 313, 12000.00, '2025-03-10', 'Successful'),
(414, 314, 8000.00, '2025-03-12', 'Failed'),
(415, 315, 18000.00, '2025-03-15', 'Successful');

-- 3.RETRIEVE STUDENTS FROM A PARTICULAR DEPARTMENT Using 'WHERE'
SELECT * FROM Student
WHERE department = 'CSE';

-- 4.DISPLAY COURSES WITH FEES BETWEEN 5000 AND 20000 Using 'BETWEEN'
SELECT * FROM Course
WHERE course_fee BETWEEN 5000 AND 20000;

-- 5.STUDENTS ENROLLED IN MULTIPLE COURSES Using 'INNER JOIN'
SELECT s.student_id, s.student_name, COUNT(DISTINCT e.course_id) AS total_courses FROM Student s
INNER JOIN Enrollment e
ON s.student_id = e.student_id
GROUP BY s.student_id, s.student_name
HAVING COUNT(DISTINCT e.course_id) > 1;

-- 6.DISPLAY ALL STUDENTS INCLUDING NOT ENROLLED STUDENTS Using 'LEFT JOIN'
SELECT s.student_id, s.student_name, e.enrollment_id, e.course_id FROM Student s
LEFT JOIN Enrollment e
ON s.student_id = e.student_id;

-- 7.COURSE-WISE ENROLLMENT REPORT Using GROUP BY and COUNT()
SELECT c.course_name, COUNT(e.enrollment_id) AS total_enrollments FROM Course c
LEFT JOIN Enrollment e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name;

-- 8.COURSES HAVING MORE THAN THREE ENROLLMENT Using HAVING
SELECT c.course_name, COUNT(e.enrollment_id) AS total_enrollments FROM Course c
INNER JOIN Enrollment e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.enrollment_id) > 3;

-- 9.TOTAL REVENUE FROM SUCCESSFUL PAYMENTS Using SUM()
SELECT SUM(amount) AS total_revenue FROM Payment
WHERE payment_status = 'Successful';

-- 10.VIEW
CREATE VIEW Student_Course_Payment_View AS
SELECT s.student_name, c.course_name, e.enrollment_date, p.payment_status FROM Student s
INNER JOIN Enrollment e
ON s.student_id = e.student_id
INNER JOIN Course c
ON e.course_id = c.course_id
LEFT JOIN Payment p
ON e.enrollment_id = p.enrollment_id;

-- DISPLAY VIEW
SELECT * FROM Student_Course_Payment_View;

-- 11.CREATE INDEX
CREATE INDEX idx_student_enrollment
ON Enrollment(student_id);

-- 12.TRANSACTION USING COMMIT
START TRANSACTION;

UPDATE Course
SET category = 'Programming and Development'
WHERE course_id = 201;

COMMIT;

-- VERIFY COMMIT
SELECT * FROM Course 
WHERE course_id = 201;

-- TRANSACTION USING ROLLBACK
START TRANSACTION;

UPDATE Course
SET category = 'Temporary Category'
WHERE course_id = 202;

ROLLBACK;

-- VERIFY ROLLBACK
SELECT * FROM Course 
WHERE course_id = 202;

-- 13. STUDENTS WHO ENROLLED BUT HAVE NOT COMPLETED PAYMENT
SELECT s.student_id, s.student_name, c.course_name, p.payment_status FROM Student s
INNER JOIN Enrollment e
ON s.student_id = e.student_id
INNER JOIN Course c
ON e.course_id = c.course_id
LEFT JOIN Payment p
ON e.enrollment_id = p.enrollment_id
WHERE p.payment_status IS NULL OR p.payment_status <> 'Successful';