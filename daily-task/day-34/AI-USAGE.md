# Day 34 - AI Usage and Review Log

## Objective
Standalone employee management CRUD exercise. 

## Prompt used

Create a Spring Boot REST CRUD API for Employee with id, name, email, department and salary. Use a controller, service, repository and JPA entity. Include create, read, update and delete endpoints.

## Review checklist and corrections

| # | Common AI issue checked | Correction in this implementation |
|---|---|---|
| 1 | Returning JPA entities directly | Added `EmployeeResponse` DTO; controller returns DTOs. |
| 2 | Incorrect create/delete status codes | POST returns 201 Created with Location; DELETE returns 204 No Content. |
| 3 | Verbs in endpoint URLs | Uses resource URLs `/api/v1/employees` and `/api/v1/employees/{id}` with HTTP methods. |
| 4 | Missing request validation | Added Jakarta validation constraints and `@Valid` on POST and PUT. |
| 5 | Field injection | Uses constructor injection in controller and service. |
| 6 | Returning all records without pagination | GET collection accepts `Pageable` and returns a `Page`. |
| 7 | Missing transaction boundaries | Service uses read-only transactions by default and write transactions on mutations. |
| 8 | No consistent error responses | Added `@RestControllerAdvice` with ProblemDetail responses. |
| 9 | Duplicate email not handled | Checks email uniqueness and returns HTTP 409 Conflict. |


