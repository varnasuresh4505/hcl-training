CREATE DATABASE IF NOT EXISTS student_management_db;

USE student_management_db;

-- Student Table
CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    city VARCHAR(50)
);

-- Course Table
CREATE TABLE Course (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    fee DECIMAL(10,2)
);

-- Enrollment Table
CREATE TABLE Enrollment (
    enrollment_id INT PRIMARY KEY,
    student_id INT,
    course_id INT,
    marks DECIMAL(5,2),

    FOREIGN KEY (student_id) REFERENCES Student(student_id),
    FOREIGN KEY (course_id) REFERENCES Course(course_id)
);

-- 10 Students Records Insertion

INSERT INTO Student VALUES
(1, 'Varna', 'varna@gmail.com', 'Chennai'),
(2, 'Priya', 'priya@gmail.com', 'Coimbatore'),
(3, 'Karthik', 'karthik@gmail.com', 'Erode'),
(4, 'Meena', 'meena@gmail.com', 'Salem'),
(5, 'John', 'john@gmail.com', 'Chennai'),
(6, 'Sneha', 'sneha@gmail.com', 'Madurai'),
(7, 'Vijay', 'vijay@gmail.com', 'Erode'),
(8, 'Anitha', 'anitha@gmail.com', 'Coimbatore'),
(9, 'Suresh', 'suresh@gmail.com', 'Salem'),
(10, 'Raj', 'raj@gmail.com', 'Madurai');


-- 5 Course Records Insertion

INSERT INTO Course VALUES
(101, 'Java', 5000),
(102, 'Python', 4500),
(103, 'SQL', 3000),
(104, 'Web Development', 6000),
(105, 'Data Science', 7000);


-- 12 Enrollment Records Insertion

INSERT INTO Enrollment VALUES
(1, 1, 101, 85),
(2, 2, 102, 90),
(3, 3, 103, 78),
(4, 4, 104, 88),
(5, 5, 101, 92),
(6, 6, 105, 95),
(7, 7, 103, 75),
(8, 8, 102, 89),
(9, 9, 104, 82),
(10, 1, 103, 91),
(11, 2, 101, 87),
(12, 3, 105, 80);

-- WHERE: Students from Chennai

SELECT * FROM Student
WHERE city = 'Chennai';

-- IN: Students from Chennai and Erode

SELECT * FROM Student
WHERE city IN ('Chennai', 'Erode');

-- BETWEEN: Courses with fees between 3000 and 6000

SELECT * FROM Course
WHERE fee BETWEEN 3000 AND 6000;

-- LIKE: Students whose names start with A

SELECT * FROM Student
WHERE student_name LIKE 'V%';

-- INNER JOIN: Display enrolled students and courses

SELECT s.student_name, c.course_name FROM Student s
INNER JOIN Enrollment e
ON s.student_id = e.student_id
INNER JOIN Course c
ON e.course_id = c.course_id;

-- LEFT JOIN: Display all students and their courses

SELECT s.student_name, c.course_name FROM Student s
LEFT JOIN Enrollment e
ON s.student_id = e.student_id
LEFT JOIN Course c
ON e.course_id = c.course_id;

-- GROUP BY, HAVING, COUNT, AVG

SELECT c.course_name, COUNT(e.student_id) AS total_students, AVG(e.marks) AS average_marks FROM Course c
LEFT JOIN Enrollment e
ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_name
HAVING COUNT(e.student_id) >= 1;

-- COMMIT AND ROLLBACK

-- Separate test database

CREATE DATABASE IF NOT EXISTS transaction_test_db;

USE transaction_test_db;

-- Test table

CREATE TABLE TestStudent (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100)
);

-- COMMIT

START TRANSACTION;

INSERT INTO TestStudent VALUES
(1, 'John');

COMMIT;

SELECT * FROM TestStudent;

-- ROLLBACK

START TRANSACTION;

INSERT INTO TestStudent VALUES
(2, 'Vijay');

ROLLBACK;

SELECT * FROM TestStudent;