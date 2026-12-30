# Assignment 10 – SOLID Principles and Design Patterns

## Objective

This assignment focuses on applying SOLID principles and commonly used design patterns in a Spring Boot Student Management System.
The main objective is to improve code organization, maintainability, flexibility, and reusability by separating responsibilities and reducing dependencies between classes.


## Tasks

### 1. Single Responsibility Principle (SRP)

The Single Responsibility Principle states that a class should have only one responsibility.

The responsibilities are separated into different classes:

- **StudentService:** Handles student-related business logic.
- **StudentValidator:** Validates student information.
- **StudentRepository:** Handles database operations.
- **StudentEmailSender:** Handles email-related operations.

This separation makes the application easier to maintain and modify.

### 2. Strategy Design Pattern

The Strategy Pattern allows us to define multiple algorithms and make them interchangeable.
A common `GradeStrategy` interface is implemented by two classes:

- **PercentageGradeStrategy:** Calculates grades based on percentage.
- **GradePointStrategy:** Calculates grades based on grade points.

Both classes implement the same interface, allowing different grading algorithms to be used through a common abstraction.

### 3. Constructor Dependency Injection

Constructor injection is used to provide dependencies to a class through its constructor.
The `StudentService` depends on the `GradeStrategy` interface instead of directly depending on a specific implementation.
This reduces tight coupling and makes the code easier to test and maintain.

### 4. Other Design Patterns

**Factory Pattern**

Used when object creation needs to be handled in a centralized way. For example, a factory can create different types of notification objects.

**Adapter Pattern**

Used to connect two incompatible interfaces. For example, an adapter can connect the application's email service interface with an external email provider.

**Repository Pattern**

Used to separate database access logic from business logic. The `StudentRepository` extends `JpaRepository` to perform database operations.

**Builder Pattern**

Used to create complex objects step by step. It makes object creation more readable, especially when a class has multiple fields.


## Conclusion

Through this assignment, SOLID principles and design patterns were applied to improve the structure of the Student Management System.
The implementation demonstrates separation of responsibilities, loose coupling, interchangeable algorithms, and reusable design approaches.
