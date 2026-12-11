DROP DATABASE IF EXISTS day23_db;
CREATE DATABASE day23_db;
USE day23_db;

CREATE TABLE Department (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(50)
);

CREATE TABLE Student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(50),
    department_id INT,
    marks INT,
    FOREIGN KEY (department_id) REFERENCES Department(department_id)
);

INSERT INTO Department VALUES
(1, 'CSE'),
(2, 'AIML'),
(3, 'IT'),
(4, 'ECE');

INSERT INTO Student VALUES
(101, 'Arun', 1, 85),
(102, 'Bala', 1, 70),
(103, 'Divya', 2, 90),
(104, 'Kavi', 2, 60),
(105, 'Ravi', 1, 80),
(106, 'Priya', 3, 75);

-- TASK 1:Display student names with department names

SELECT s.student_name, d.department_name FROM Student s
INNER JOIN Department d
ON s.department_id = d.department_id;

-- TASK 2:Calculate average marks for each department

SELECT d.department_name, AVG(s.marks) AS average_marks FROM Department d
INNER JOIN Student s
ON d.department_id = s.department_id
GROUP BY d.department_id, d.department_name;

-- TASK 3:Display departments having more than 0 students
-- AI error

-- SELECT d.department_name, COUNT(*) AS total_students FROM Department d
-- LEFT JOIN Student s
-- ON d.department_id = s.department_id
-- GROUP BY d.department_id, d.department_name
-- HAVING COUNT(*) > 0;

-- CORRECTED TASK 3:To display departments having more than 0 students

SELECT d.department_name, COUNT(s.student_id) AS total_students FROM Department d
LEFT JOIN Student s
ON d.department_id = s.department_id
GROUP BY d.department_id, d.department_name
HAVING COUNT(s.student_id) > 0;