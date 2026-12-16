# Assignment 6 – Student Management REST API

## Project Description
This project is a Student Management REST API developed using Spring Boot. It allows users to perform CRUD operations on student records.

## Project Structure
- **Controller:** Handles incoming HTTP requests.
- **Service:** Contains business logic.
- **Repository:** Communicates with the database.
- **Entity:** Represents the student database table.
- **DTO:** Transfers student request and response data.
- **Exception:** Handles errors globally.

## API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| POST | `/api/students` | Add a new student |
| PUT | `/api/students/{id}` | Update student details |
| PATCH | `/api/students/{id}` | Update selected student details |
| DELETE | `/api/students/{id}` | Delete a student |

## Database Configuration
- Database: MySQL
- Database Name: `student_db`
- Table Name: `students`

## Validation and Exception Handling
- Bean Validation is used to validate incoming student data.
- `@Valid` is used to trigger validation.
- `@ControllerAdvice` is used for centralized exception handling.
- Appropriate HTTP status codes are returned for success and error responses.

## API Documentation – Swagger
Swagger UI is used to view and test the REST API endpoints.

**Swagger UI URL:**
`http://localhost:8080/swagger-ui/index.html`

**OpenAPI JSON URL:**
`http://localhost:8080/v3/api-docs`


