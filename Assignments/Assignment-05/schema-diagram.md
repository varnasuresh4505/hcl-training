
# Database Schema Diagram

## Student Course Management System
STUDENT                         COURSE
        +------------------+            +------------------+
        | student_id (PK)    |             | course_id (PK)    |
        | student_name     |             | course_name      |
        | email                   |             | fee                      |
        | city                      |             +------------------+
        +------------------+                     |
                 |                                          |
                 | 1                                     1|
                 |                                          |
                 |                                          |
                 +----------++--------------+
                            |   |
                     +--------------------+
                     |     ENROLLMENT     |
                     +--------------------+
                     | enrollment_id (PK)  |
                     | student_id (FK)        |
                     | course_id (FK)         |
                     | marks                      |
                     +--------------------+
1. Student to Enrollment: One-to-Many.
2. Course to Enrollment: One-to-Many.
3. Student to Course: Many-to-Many through Enrollment.

## Keys

- Student: student_id is the Primary Key.
- Course: course_id is the Primary Key.
- Enrollment: enrollment_id is the Primary Key.
- Enrollment.student_id references Student.student_id.
- Enrollment.course_id references Course.course_id.
