# Assignment 10 — Class Diagram Summary

## SRP refactoring

```mermaid
flowchart TD
    A[StudentService: coordinates registration] --> B[StudentValidator: validates student data]
    A --> C[StudentRepository: saves student data]
    A --> D[StudentEmailSender: notification abstraction]
    D --> E[LoggingStudentEmailSender: demo implementation]
```

## Strategy Pattern and constructor injection

```mermaid
classDiagram
    class GradeStrategy {
      <<interface>>
      +calculateGrade(marks) String
    }
    class PercentageGradeStrategy
    class GradePointStrategy
    class StudentService {
      -GradeStrategy gradeStrategy
    }
    GradeStrategy <|.. PercentageGradeStrategy
    GradeStrategy <|.. GradePointStrategy
    StudentService --> GradeStrategy : constructor injection
```
