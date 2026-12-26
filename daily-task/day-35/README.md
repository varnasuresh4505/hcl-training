# Day 35 – Project Build Day: Service 1

## 1. Objective

To understand and practice code review in Spring Boot applications by evaluating project architecture, identifying coding issues, checking implementation against the concept requirements, and suggesting appropriate improvements.

## 2. Project Concept Review

### Application Architecture

A Spring Boot application should follow a layered architecture to maintain separation of concerns and improve maintainability.

| Layer | Responsibility |
|---|---|
| Controller | Handles HTTP requests and responses |
| Service | Contains business logic |
| Repository | Handles database operations |
| Entity | Represents database tables |
| DTO | Transfers data between client and application |
| Exception | Handles application errors |

### Important Concepts Reviewed

1. **REST API:** Use appropriate HTTP methods, resource-based URLs, and status codes.
2. **DTO:** Separate API request and response objects from database entities.
3. **Validation:** Validate incoming data using Jakarta Bean Validation.
4. **Dependency Injection:** Prefer constructor-based dependency injection.
5. **Exception Handling:** Use centralized exception handling with `@RestControllerAdvice`.
6. **JPA:** Use Spring Data JPA repositories for database operations.
7. **Pagination:** Use pagination for collection endpoints where appropriate.
8. **Transaction Management:** Use `@Transactional` to maintain database consistency.

## 3. Learning Outcomes

- Understood Spring Boot layered architecture.
- Learned how to review another developer's code.
- Identified common coding mistakes.
- Improved understanding of REST API standards.
- Learned the importance of validation and exception handling.
- Understood transaction management.
- Practiced collaborative code review.

## 4. Conclusion

This task provided practical understanding of Spring Boot code review practices. It helped develop the ability to identify coding issues, evaluate application architecture, suggest improvements, and maintain code quality.
