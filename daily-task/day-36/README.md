# Day 36 – Sprint 3 Review: Swagger Demo

## Project: College Timetable & Attendance System

### 1. Objective

The objective of this task is to review the completed Auth Service for the College timtable & Attendance system.

The review includes:
- Demonstrating the Auth Service REST APIs using Swagger UI.
- Explaining the functionality of each endpoint.
- Answering technical questions about the implementation.
- Reviewing what went well and what needs improvement.
- Updating the backlog and planning Sprint 4.

---

### 2. Service Overview – Auth Service

The Auth Service is responsible for user authentication and authorization in the College Timetable & Attendance System. It manages user registration, login, password encryption, JWT token generation, and role-based access control.


### 3. Main Features Implemented

| Feature | Description |
|---|---|
| User Registration | Allows new students to register. |
| User Login | Authenticates users using email and password. |
| Password Encryption | Uses BCrypt to securely store passwords. |
| JWT Authentication | Generates a JWT token after successful login. |
| Get Current User | Retrieves the authenticated user's details. |
| Role-Based Authorization | Restricts access based on user roles. |
| Protected Endpoint | Verifies access to restricted endpoints. |

### 4. Swagger API Demonstration

Swagger UI is used to view, test, and demonstrate the REST API endpoints.

**Swagger URL:**

`http://localhost:8081/swagger-ui/index.html`

**Endpoints demonstrated:**

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/auth/register` | Registers a new student. |
| POST | `/api/auth/login` | Authenticates a user and returns a JWT token. |
| GET | `/api/auth/me` | Retrieves the currently authenticated user's details. |
| GET | `/api/auth/admin-test` | Tests access to an Admin-protected endpoint. |


### 5. Demonstration Steps

1. Start the Auth Service application.
2. Open Swagger UI in the browser.
3. Demonstrate student registration with valid details.
4. Demonstrate login using the registered credentials.
5. Verify that a JWT token is generated after successful login.
6. Use the token through Swagger's Authorize option.
7. Test the authenticated user endpoint.
8. Test the protected Admin endpoint with different user roles.
9. Explain the authentication and authorization flow.

### 6. Sprint 3 Retrospective

#### What Went Well

- Successfully implemented the Auth Service.
- Integrated Spring Boot with MySQL.
- Implemented user registration and login.
- Implemented BCrypt password encryption.
- Integrated JWT-based authentication.
- Implemented role-based access control.
- Tested REST APIs using Swagger UI.

#### What Needs Improvement

- Add more negative test cases for invalid credentials and unauthorized access.
- Improve exception handling and API documentation.
- Review security configurations and endpoint permissions.

### 7. Conclusion

The Sprint 3 review focuses on demonstrating the completed Auth Service through Swagger UI and evaluating its functionality.
The service provides user registration, login, JWT-based authentication, password encryption, and role-based authorization.
The retrospective identifies improvements for better security, testing, and integration. The identified improvements will be considered during Sprint 4.
