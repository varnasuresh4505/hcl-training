# Student Management System – Backend Testing and Code Quality

## 1. Project Overview

The Student Management System is a Spring Boot application developed to demonstrate backend testing techniques and code quality analysis.

The application supports basic student management operations and grade calculation. The main focus of this assignment is writing unit tests, parameterized tests, Mockito tests, REST API tests, and generating code coverage reports.


## 2. Project Structure

```text
student-management/
│
├── src/
│   ├── main/
│   │   ├── java/com/example/student/
│   │   │   ├── controller/
│   │   │   │   └── StudentController.java
│   │   │   ├── model/
│   │   │   │   └── Student.java
│   │   │   ├── repository/
│   │   │   │   └── StudentRepository.java
│   │   │   ├── service/
│   │   │   │   ├── GradeCalculator.java
│   │   │   │   └── StudentService.java
│   │   │   └── StudentManagementApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/com/example/student/
│           ├── controller/
│           │   └── StudentControllerTest.java
│           ├── service/
│           │   ├── GradeCalculatorTest.java
│           │   └── StudentServiceTest.java
│           └── StudentManagementApplicationTests.java
│
├── pom.xml
└── README.md
```

## 3. Features Implemented

- Add a student.
- Retrieve a student by ID.
- Retrieve all students.
- Calculate student grades based on marks.
- Validate marks between 0 and 100.
- Handle students who cannot be found.

### Grade Calculation Rules

| Marks | Grade |
|---|---|
| 0–49 | F |
| 50–74 | D |
| 75–100 | A |

Marks outside the range of 0–100 result in an IllegalArgumentException.

## 4. Testing Implementation

### A. JUnit 5 Unit Testing

JUnit 5 is used to test the GradeCalculator class and verify whether the grade calculation logic produces the expected results.

### B. Parameterized Testing

Parameterized tests are implemented using `@ParameterizedTest` and `@CsvSource`.

The following boundary values are tested:

- 0
- 49
- 50
- 74
- 75
- 100

Invalid marks such as -1 and 101 are also tested.

### C. Mockito Testing

Mockito is used to create mock dependencies for StudentRepository and GradeCalculator.

The tests verify:
- Student creation.
- Student retrieval by ID.
- Handling of unavailable students.
- Retrieving all students.
- Student grade calculation.
- Preventing student saving when marks are invalid.

### D. MockMvc REST API Testing

MockMvc is used to test the Student REST endpoint without manually starting the application.

**Endpoint tested:**

`GET /api/students/1`

The test verifies:
- HTTP response status.
- Student ID.
- Student name.
- Student email.
- Student marks.
- Service method invocation.

## 5. Test Execution

### Test Results

| Metric | Result |
|---|---:|
| Total tests | 16 |
| Passed | 16 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |

**Build Status:** BUILD SUCCESS

## 6. Code Coverage – JaCoCo

JaCoCo is used to measure how much of the application code is executed during testing.

Generate the coverage report using:

```bash
mvn clean verify
```

The HTML report is generated at:

```text
target/site/jacoco/index.html
```

### Coverage Results

| Package | Instruction Coverage |
|---|---:|
| Model | 72% |
| Main application package | 37% |
| Service | 100% |
| Controller | 100% |
| **Overall** | **88%** |

**Branch Coverage:** 100%

Code coverage indicates which instructions and branches were executed during testing. It does not guarantee that the application is completely free from defects.


## 7. Conclusion

This assignment demonstrates the importance of backend testing and code quality analysis in Spring Boot development.

JUnit 5 was used for unit and parameterized testing, Mockito was used for dependency mocking, and MockMvc was used for REST API testing.

JaCoCo generated an overall instruction coverage of 88%, with 100% branch coverage. IntelliJ IDEA inspection was also performed to identify potential code quality and security issues.

All 16 tests passed successfully, and the Maven build completed successfully.