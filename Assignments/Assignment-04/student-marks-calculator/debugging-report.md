## 1. Problem Statement

Create a Java Maven project using the standard directory structure. Add an external dependency, execute Maven build phases, identify and correct a logical error using debugging, and analyze a Java stack trace.

## 2. Project Description

The Student Marks Calculator is a simple Java application that calculates the average marks of a student and assigns a grade based on the average.

## 3. External Dependency

**Dependency:** JUnit 5

**Purpose:** JUnit is used to write and execute test cases to verify the correctness of the Java program.

## 4. Logical Error Identification

Initially, the average calculation contained the following error:

```java
return total / 2.0;
```

The program divided the total marks by 2 instead of 3.

For example:

- Mark 1 = 80
- Mark 2 = 70
- Mark 3 = 90
- Total = 240
- Expected average = 80.0
- Actual average = 120.0

The incorrect average also caused the program to display the wrong grade.

## 5. Testing Using JUnit

Two test cases were created:

1. `testCalculateAverage()` – checks whether the average is calculated correctly.
2. `testCalculateGrade()` – checks whether the correct grade is returned.

**Initial Maven test result:**

- Tests run: 2
- Failures: 1
- Errors: 0
- Passed: 1

The average test failed because the actual result was 120.0 instead of the expected 80.0.

## 6. Debugging and Correction

The program was opened in Visual Studio Code for debugging.

A breakpoint was placed inside the `calculateAverage()` method to inspect the input marks and total.

**Identified correction:**

```java
return total / 3.0;
```

The divisor was changed from 2.0 to 3.0 to calculate the correct average.

*Add the actual debugger observations and a screenshot after successfully completing the debugging session.*

## 7. Stack Trace Analysis

*Complete this section after performing the stack trace exercise.*

- Exception Type:
- Cause of Exception:
- Location of Error:
- Steps to Debug and Fix:

## 8. Maven Commands

The following Maven commands are used for the project:

```bash
mvn clean compile
mvn test
mvn package
