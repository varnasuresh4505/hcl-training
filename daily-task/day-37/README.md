# Day 37 – Authentication & Authorization

## Objective

This project implements authentication and role-based authorization in the Books REST API using Spring Security.
It secures API endpoints using database-backed user accounts, BCrypt password encoding, HTTP Basic authentication, and role-based access control.


## Features Implemented

### 1. Database-backed Authentication

- User accounts are stored in the MySQL database.
- Implemented a custom `UserDetailsService` to retrieve users from the database.
- Passwords are securely encoded using BCrypt.
- Configured HTTP Basic authentication.

### 2. Role-Based Authorization

Two roles are supported:

| Role | Permissions |
|---|---|
| USER | View books and create borrowings |
| ADMIN | View, create, update, and delete books |

### 3. Spring Security Configuration

Implemented a `SecurityFilterChain` to configure:

- Public access to Swagger endpoints.
- Role-based access to Books API endpoints.
- Authentication for protected endpoints.
- Stateless session management.
- Custom authentication and authorization error handlers.
- CORS configuration.

### 4. Method-Level Security

Enabled method-level security using `@EnableMethodSecurity` and `@PreAuthorize` to apply authorization rules at the controller or service method level.

### 5. Custom JSON Error Responses

Implemented custom handlers:

- `JsonAuthenticationEntryPoint` – handles unauthenticated requests with HTTP 401 Unauthorized.
- `JsonAccessDeniedHandler` – handles unauthorized access by authenticated users with HTTP 403 Forbidden.

### 6. CSRF and CORS Configuration

- Configured CORS to allow requests from specified frontend origins.
- Disabled CSRF for the stateless REST API used in this assignment.

## Database Configuration

Database name: `books_db`

The application uses MySQL as its database.

Flyway manages database schema changes through versioned SQL migration files.

### User Table

Migration file:

`V5__create_app_users_table.sql`

The migration creates the `app_users` table with the following columns:

| Column | Description |
|---|---|
| id | Primary key |
| username | Unique username |
| password | BCrypt-encoded password |
| role | USER or ADMIN |
| enabled | Account status |
| created_at | Account creation timestamp |


## API Security Rules

| Endpoint | Access |
|---|---|
| Swagger UI and OpenAPI documentation | Public |
| GET `/api/v1/books/**` | USER, ADMIN |
| POST `/api/v1/borrowings/**` | USER, ADMIN |
| Other `/api/v1/books/**` operations | ADMIN |
| Other protected endpoints | Authenticated users |


## API Testing Using Thunder Client

Thunder Client in Visual Studio Code is used to test the Books REST API.

Authentication type: **Basic Auth**

### Test Cases

| Test | User | Expected Result |
|---|---|---|
| Access books without credentials | None | 401 Unauthorized |
| View books | USER | 200 OK |
| Create a book | USER | 403 Forbidden |
| Create a book | ADMIN | 201 Created |
| Update a book | ADMIN | 200 OK |
| Create a borrowing | USER | 201 Created |
| Delete a book | ADMIN | 204 No Content |

Actual response codes may depend on the controller implementation and request data.


## Conclusion

Successfully implemented authentication and role-based authorization in the Books REST API using Spring Security, database-backed users, BCrypt password encoding, URL-based access control, method-level security, and custom JSON security error responses.