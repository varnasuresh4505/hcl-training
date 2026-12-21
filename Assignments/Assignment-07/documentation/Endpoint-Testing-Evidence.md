# Assignment 7 – Endpoint Testing Evidence

## 1. Introduction

The application endpoints were tested using Thunder Client in Visual Studio Code.

The tests verify user registration, login, JWT authentication and role-based authorization.

## 2. Test Environment

- Application: Spring Boot
- Server: localhost
- Port: 8080
- Database: MySQL (`securityjwt_db`)
- API Testing Tool: Thunder Client

## 3. Test Credentials

The following credentials are for local development and testing only.

| Role | Username | Password |
|---|---|---|
| ADMIN | admin | Admin@123 |
| STUDENT | student | Student@123 |
| STUDENT | varna | Varna@123 |

Do not use these sample credentials in a production environment.

## 4. Endpoint Testing Results

| No. | Test Scenario | HTTP Method | Endpoint | Expected Result | Actual Result |
|---|---|---|---|---|---|
| 1 | Register a new student | POST | `/api/auth/register` | 200 OK | 200 OK |
| 2 | Login as a student | POST | `/api/auth/login` | 200 OK | 200 OK |
| 3 | Login as an admin | POST | `/api/auth/login` | 200 OK | 200 OK |
| 4 | Student accesses student profile | GET | `/api/student/profile` | 200 OK | 200 OK |
| 5 | Student accesses admin dashboard | GET | `/api/admin/dashboard` | 403 Forbidden | 403 Forbidden |
| 6 | Admin accesses admin dashboard | GET | `/api/admin/dashboard` | 200 OK | 200 OK |
| 7 | Admin accesses student profile | GET | `/api/student/profile` | 403 Forbidden | 403 Forbidden |
| 8 | Access student profile without a token | GET | `/api/student/profile` | 401 Unauthorized | 401 Unauthorized |
| 9 | Login with an incorrect password | POST | `/api/auth/login` | 401 Unauthorized | 401 Unauthorized |

## 5. Important Request Details

### Registration

**Method:** POST

**URL:** `http://localhost:8080/api/auth/register`

Request body:

```json
{
    "username": "varna",
    "password": "Varna@123"
}
```

### Student Login

**Method:** POST

**URL:** `http://localhost:8080/api/auth/login`

Request body:

```json
{
    "username": "varna",
    "password": "Varna@123"
}
```

The response contains a JWT token.

### Admin Login

**Method:** POST

**URL:** `http://localhost:8080/api/auth/login`

Request body:

```json
{
    "username": "admin",
    "password": "Admin@123"
}
```

The response contains an ADMIN JWT token.

### Accessing a Protected Endpoint

**Method:** GET

**URL:** `http://localhost:8080/api/student/profile`

Authorization:

- Select Bearer Token in Thunder Client.
- Paste the student JWT received from login.
- Send the request.

Expected response:

```text
Welcome to Student Profile!
```

## 6. Test Summary

The following functionality was successfully tested:

- Student registration
- Student login
- Admin login
- JWT token generation
- Student access to student endpoint
- Admin access to admin endpoint
- Restriction of student access to admin endpoint
- Restriction of admin access to student endpoint
- Unauthorized access without a token
- Login failure with an incorrect password

## 7. Screenshot Evidence

Screenshots of the Thunder Client test results are stored in the `screenshot-proof` folder.

The screenshots provide visual evidence of successful authentication, protected endpoint access and role-based authorization.
