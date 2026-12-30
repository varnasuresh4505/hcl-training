# Day 37 - Authentication and Authorization (Books API)

## Overview

This task secures the existing Books REST API using Spring Security, database-backed users, BCrypt password hashing, and role-based access control.

## Technologies

- Java 21 or later
- Spring Boot 4.2.0
- Spring Security
- Spring Data JPA
- MySQL 8
- Flyway
- Maven
- Postman
- Springdoc OpenAPI

## Security implementation

- `SecurityConfig` defines the `SecurityFilterChain`, HTTP Basic authentication, stateless sessions, CORS, and URL authorization.
- `DatabaseUserDetailsService` loads users from the `app_users` table.
- `BCryptPasswordEncoder` hashes passwords before they are stored.
- `@EnableMethodSecurity` enables method-level authorization.
- `@PreAuthorize` protects book read/write operations and borrowing.
- `JsonAuthenticationEntryPoint` returns a JSON 401 response.
- `JsonAccessDeniedHandler` returns a JSON 403 response.

## Roles and access

| Operation | USER | ADMIN |
|---|---:|---:|
| Read/search books | Yes | Yes |
| Create, update, patch, delete books | No | Yes |
| Update book availability | No | Yes |
| Create a borrowing | Yes | Yes |
| Swagger and OpenAPI documentation | Public | Public |

Unauthenticated requests to protected endpoints return **401 Unauthorized**. An authenticated user without the required role receives **403 Forbidden**.

## Database setup

Create the database if it does not already exist:

```sql
CREATE DATABASE books_db;
```

Set your MySQL password before running the application.

**Windows PowerShell:**

```powershell
$env:DB_PASSWORD = "your_mysql_password"
```

The application uses these defaults:

- Database URL: `jdbc:mysql://localhost:3306/books_db`
- Database username: `root`

If your MySQL username or URL differs, set `DB_USERNAME` or `DB_URL` as well.

Flyway applies the existing migrations, including `V5__create_app_users_table.sql`, which creates the `app_users` table.

## Local demo accounts

For convenient local assignment testing, the application creates these accounts on first startup if they do not already exist:

| Role | Username | Password |
|---|---|---|
| ADMIN | `admin` | `Admin@123` |
| USER | `user` | `User@123` |

Passwords are BCrypt-encoded before saving. Existing usernames are not overwritten on subsequent starts.

These are local demo credentials only. Change or override them before deploying anywhere beyond local development. Optional overrides:

```powershell
$env:APP_ADMIN_USERNAME = "admin"
$env:APP_ADMIN_PASSWORD = "your_admin_password"
$env:APP_USER_USERNAME = "user"
$env:APP_USER_PASSWORD = "your_user_password"
```

## Run the application

From the project directory:

```powershell
mvn clean spring-boot:run
```

The API runs at `http://localhost:8080`.

- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## Postman testing

Import `postman/Day-37-Books-API.postman_collection.json` into Postman. The collection contains requests for:

1. Unauthenticated request → 401
2. Invalid credentials → 401
3. USER reads books → 200
4. USER attempts to create a book → 403
5. ADMIN reads books → 200
6. ADMIN creates a book → 201
7. USER creates a borrowing → 201 (requires an available book ID)

Select **Basic Auth** on individual requests or use the credentials already configured in the collection. Verify the borrowing request uses an available book.

## CORS and CSRF

CORS is configured for the local frontend origins `http://localhost:5173` and `http://localhost:3000`. Postman is not restricted by browser CORS rules.

CSRF is disabled for this stateless REST API exercise, which uses HTTP Basic authentication from Postman. Revisit this configuration if the application later uses browser sessions or cookie-based authentication.

## Git commit

```bash
git add .
git commit -m "day-37: authentication-authorization"
```
