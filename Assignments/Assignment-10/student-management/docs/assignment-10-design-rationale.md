# Assignment 10 — SOLID and Design Patterns

## 1. Single Responsibility Principle (SRP)

**Definition:** A class should have one responsibility and one main reason to change.

### Design issue identified

The student registration workflow needs to validate student details, persist the student, and send a welcome notification. Keeping validation rules, database logic, and email-delivery code in one class would give that class several reasons to change.

In this project, `StudentService` coordinates the registration use case. It delegates the individual responsibilities to separate collaborators:

- `StudentValidator` validates the student's name, email, and marks.
- `StudentRepository` handles persistence through Spring Data JPA.
- `StudentEmailSender` defines the email-notification abstraction; `LoggingStudentEmailSender` is a safe demonstration implementation that logs a simulated notification rather than contacting an SMTP server.
- `StudentService` coordinates the student use case and does not contain the validation rules, persistence implementation, or email-delivery implementation.

### SRP class sketch

```mermaid
classDiagram
    class StudentService {
      -StudentRepository studentRepository
      -StudentValidator studentValidator
      -GradeStrategy gradeStrategy
      -StudentEmailSender studentEmailSender
      +addStudent(Student) Student
      +getStudentById(Long) Student
      +getAllStudents() List~Student~
      +getStudentGrade(Long) String
    }
    class StudentValidator {
      +validate(Student) void
    }
    class StudentRepository {
      <<interface>>
      +save(Student) Student
      +findById(Long) Optional
    }
    class StudentEmailSender {
      <<interface>>
      +sendWelcomeEmail(Student) void
    }
    class LoggingStudentEmailSender {
      +sendWelcomeEmail(Student) void
    }
    StudentService --> StudentValidator : delegates validation
    StudentService --> StudentRepository : delegates persistence
    StudentService --> StudentEmailSender : delegates notification
    LoggingStudentEmailSender ..|> StudentEmailSender
```

## 2. Strategy Pattern

**Definition:** The Strategy Pattern defines a family of algorithms, puts each algorithm in a separate class, and makes them interchangeable through a common interface.

This project defines `GradeStrategy` with two implementations:

- `PercentageGradeStrategy`: A for 75–100, D for 50–74, and F for 0–49.
- `GradePointStrategy`: A for 90–100, B for 80–89, C for 70–79, D for 60–69, and F for 0–59.

Both algorithms accept marks and return a grade string, but apply different grading rules.

```mermaid
classDiagram
    class GradeStrategy {
      <<interface>>
      +calculateGrade(int) String
    }
    class PercentageGradeStrategy {
      +calculateGrade(int) String
    }
    class GradePointStrategy {
      +calculateGrade(int) String
    }
    class StudentService {
      -GradeStrategy gradeStrategy
      +getStudentGrade(Long) String
    }
    GradeStrategy <|.. PercentageGradeStrategy
    GradeStrategy <|.. GradePointStrategy
    StudentService --> GradeStrategy : uses
```

## 3. Constructor Injection and Dependency Inversion

`StudentService` receives a `GradeStrategy` and a `StudentEmailSender` through its constructor. It depends on interfaces rather than directly creating concrete implementations. Spring supplies the percentage strategy using `@Qualifier("percentageGradeStrategy")` because two `GradeStrategy` beans exist.

This reduces tight coupling and makes the service easier to test. A different grading algorithm can be supplied without changing the service's business logic.

## 4. Other design pattern use cases

| Pattern | Suitable Student Management use case | Explanation |
|---|---|---|
| Factory | Create Email, SMS, or in-app notification objects based on notification type | Centralizes object creation and hides concrete class selection from the caller. |
| Adapter | Integrate a third-party email provider with the application's `StudentEmailSender` interface | Converts the application's expected method calls into the provider's API. |
| Repository | `StudentRepository` extending `JpaRepository<Student, Long>` | Separates persistence operations from business logic. This pattern is already used in the project. |
| Builder | Create a `Student` object when it has many optional fields | Allows readable, step-by-step object construction. A builder is not required for the current small `Student` model. |

These are identified use cases; Factory, Adapter, and Builder are not added as unused abstractions because the current application does not yet need them.

## 5. Why unnecessary patterns should be avoided

A design pattern should solve an actual design problem. Introducing a pattern without a need can add extra interfaces, classes, indirection, and configuration. Developers then have more code to understand, test, and maintain. A simple solution is preferable when it meets the requirement clearly.

## 6. Implementation note

`LoggingStudentEmailSender` is a demonstration implementation. It logs that a welcome notification would be sent, without sending a real email or logging the student's email address. A production application can provide another `StudentEmailSender` implementation backed by an approved SMTP or email-provider integration.
