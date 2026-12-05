# Day 18 – Database Normalization Workshop

## 1. Understanding the Original Table

The original table, `college_registrations`, contains student information, course details, faculty information, and fee details in a single table.

This design stores some information repeatedly whenever a student registers for multiple courses. Therefore, normalization is required to organize the data and reduce duplication.

## 2. First Normal Form (1NF)

A table satisfies First Normal Form when:

- Every column contains only one atomic value.
- There are no repeating groups or multiple values in a single cell.
- Every record can be uniquely identified.

### Applying 1NF

The original `college_registrations` table already follows 1NF because each column contains a single value and each registration is stored as a separate row.

**Composite Primary Key:** `(Student_ID, Course_ID)`

The combination of these two columns uniquely identifies each student-course registration in the given dataset.

### Issues in the Original Table

- Student information is repeated when a student registers for multiple courses.
- Course and faculty details appear in multiple records.
- Changes to student or faculty information may require updating several rows.
- Deleting a registration could unintentionally remove the only stored details of a course.
- Student and course information cannot easily be inserted independently of a registration.

## 3. Second Normal Form (2NF)

A table is in Second Normal Form when:

- It already satisfies 1NF.
- Every non-key attribute depends on the complete primary key.
- Partial dependencies are eliminated.

### Identifying Partial Dependencies

The composite primary key is `(Student_ID, Course_ID)`.

However, some attributes depend on only one part of this key:

- `Student_ID` determines `Student_Name` and `Student_Email`.
- `Course_ID` determines `Course_Name`, `Faculty_ID`, `Faculty_Name`, and `Fee`.

These are partial dependencies because the non-key attributes do not depend on the entire composite key.

### Splitting the Table into 2NF

**Table 1: Students**

| Student_ID (PK) | Student_Name | Student_Email |
|---|---|---|
| S101 | Arun | arun@mail.com |
| S102 | Priya | priya@mail.com |
| S103 | Rahul | rahul@mail.com |

**Table 2: Courses**

| Course_ID (PK) | Course_Name | Faculty_ID | Faculty_Name | Fee |
|---|---|---|---|---:|
| C101 | Java | F01 | Kumar | 5000 |
| C102 | Python | F02 | Ravi | 4500 |
| C103 | SQL | F03 | Meena | 4000 |

**Table 3: Registrations**

| Student_ID (PK, FK) | Course_ID (PK, FK) | Semester |
|---|---|---|
| S101 | C101 | 1 |
| S101 | C102 | 1 |
| S102 | C101 | 1 |
| S103 | C103 | 2 |

### 2NF Outcome

- Student details are maintained independently.
- Course information is separated from student registration details.
- The Registrations table connects students with their selected courses.
- Partial dependencies have been eliminated.

**Remaining issue:** Faculty names are still stored in the Courses table. Faculty information should be maintained separately to remove the transitive dependency.

## 4. Third Normal Form (3NF)

A table satisfies Third Normal Form when:

- It already follows 2NF.
- It does not contain transitive dependencies.
- Non-key attributes depend directly on the primary key.

### Identifying the Transitive Dependency

In the Courses table:

- `Course_ID` determines `Faculty_ID`.
- `Faculty_ID` determines `Faculty_Name`.

Therefore, the dependency can be represented as:

`Course_ID → Faculty_ID → Faculty_Name`

Here, Faculty_Name depends on Course_ID indirectly through Faculty_ID. This is a transitive dependency.

### Final Decomposition into 3NF Tables

**Table 1: Students**

| Student_ID (PK) | Student_Name | Student_Email |
|---|---|---|
| S101 | Arun | arun@mail.com |
| S102 | Priya | priya@mail.com |
| S103 | Rahul | rahul@mail.com |

**Table 2: Faculty**

| Faculty_ID (PK) | Faculty_Name |
|---|---|
| F01 | Kumar |
| F02 | Ravi |
| F03 | Meena |

**Table 3: Courses**

| Course_ID (PK) | Course_Name | Faculty_ID (FK) | Fee |
|---|---|---|---:|
| C101 | Java | F01 | 5000 |
| C102 | Python | F02 | 4500 |
| C103 | SQL | F03 | 4000 |

**Table 4: Registrations**

| Student_ID (PK, FK) | Course_ID (PK, FK) | Semester |
|---|---|---|
| S101 | C101 | 1 |
| S101 | C102 | 1 |
| S102 | C101 | 1 |
| S103 | C103 | 2 |

### 3NF Outcome

- Student records are maintained in the Students table.
- Faculty details are stored separately in the Faculty table.
- Each course refers to its faculty through Faculty_ID.
- Registrations maintain the connection between students and courses.
- Partial and transitive dependencies have been removed.

The final normalized database consists of four tables: **Students, Faculty, Courses, and Registrations**.

## 5. Final ER Diagram

```mermaid
erDiagram
    STUDENTS ||--o{ REGISTRATIONS : makes
    COURSES ||--o{ REGISTRATIONS : includes
    FACULTY ||--o{ COURSES : teaches

    STUDENTS {
        string Student_ID PK
        string Student_Name
        string Student_Email
    }

    FACULTY {
        string Faculty_ID PK
        string Faculty_Name
    }

    COURSES {
        string Course_ID PK
        string Course_Name
        string Faculty_ID FK
        decimal Fee
    }

    REGISTRATIONS {
        string Student_ID PK, FK
        string Course_ID PK, FK
        int Semester
    }
```

## 6. Relationship Cardinalities

1. **Students to Registrations (1:N):** A student can have multiple course registration records, while each registration belongs to one student.

2. **Courses to Registrations (1:N):** A course can appear in several student registrations, while each registration refers to one course.

3. **Faculty to Courses (1:N):** One faculty member can teach multiple courses, while each course is assigned to one faculty member in this design.

4. **Students to Courses (M:N):** A student can select multiple courses, and each course can be selected by multiple students. This many-to-many relationship is implemented through the Registrations table.

## 7. Conclusion

Database normalization organizes related information into separate tables and establishes relationships using primary and foreign keys. Applying 1NF, 2NF, and 3NF to the college registration data reduces unnecessary duplication, avoids insertion, update, and deletion anomalies, and improves data consistency. The final structure provides a more organized and maintainable database design.