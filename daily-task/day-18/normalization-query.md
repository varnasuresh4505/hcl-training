```sqlCREATE DATABASE college_db;

-- Select the database
USE college_db;


-- 1. Create Student details table
CREATE TABLE Students (
    student_id VARCHAR(10) PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    student_email VARCHAR(100) UNIQUE NOT NULL
);


-- 2. Create Faculty details table
CREATE TABLE Faculty (
    faculty_id VARCHAR(10) PRIMARY KEY,
    faculty_name VARCHAR(100) NOT NULL
);


-- 3. Create Course information table
CREATE TABLE Courses (
    course_id VARCHAR(10) PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    faculty_id VARCHAR(10) NOT NULL,
    fee DECIMAL(10, 2) NOT NULL,
    CONSTRAINT fk_course_faculty
        FOREIGN KEY (faculty_id)
        REFERENCES Faculty(faculty_id)
);


-- 4. Create Student-Course mapping table
CREATE TABLE Registrations (
    student_id VARCHAR(10),
    course_id VARCHAR(10),
    semester INT NOT NULL,
    PRIMARY KEY (student_id, course_id),
    CONSTRAINT fk_registration_student
        FOREIGN KEY (student_id)
        REFERENCES Students(student_id),
    CONSTRAINT fk_registration_course
        FOREIGN KEY (course_id)
        REFERENCES Courses(course_id)
);


-- Add faculty information
INSERT INTO Faculty (faculty_id, faculty_name) VALUES
('F01', 'Kumar'),
('F02', 'Ravi'),
('F03', 'Meena');


-- Add student information
INSERT INTO Students (student_id, student_name, student_email) VALUES
('S101', 'Arun', 'arun@mail.com'),
('S102', 'Priya', 'priya@mail.com'),
('S103', 'Rahul', 'rahul@mail.com');


-- Add available courses
INSERT INTO Courses (course_id, course_name, faculty_id, fee) VALUES
('C101', 'Java', 'F01', 5000),
('C102', 'Python', 'F02', 4500),
('C103', 'SQL', 'F03', 4000);


-- Register students for their courses
INSERT INTO Registrations (student_id, course_id, semester) VALUES
('S101', 'C101', 1),
('S101', 'C102', 1),
('S102', 'C101', 1),
('S103', 'C103', 2);


-- Retrieve complete registration information
SELECT
    s.student_id,
    s.student_name,
    s.student_email,
    c.course_id,
    c.course_name,
    f.faculty_name,
    c.fee,
    r.semester
FROM Registrations AS r
INNER JOIN Students AS s
    ON r.student_id = s.student_id
INNER JOIN Courses AS c
    ON r.course_id = c.course_id
INNER JOIN Faculty AS f
    ON c.faculty_id = f.faculty_id;
```