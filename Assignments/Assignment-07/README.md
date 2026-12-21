# Assignment 7 — Spring Security and JWT

## Project Overview
This project demonstrates authentication and role-based authorization using Spring Security and JSON Web Tokens (JWT).

## Features
- User registration
- User login
- Password encryption using BCrypt
- JWT token generation
- JWT token validation
- Stateless authentication
- Role-based authorization (ADMIN and STUDENT)
- Protected REST API endpoints

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/auth/register | Register a student |
| POST | /api/auth/login | User login |
| GET | /api/admin/dashboard | Admin dashboard |
| GET | /api/student/profile | Student profile |

## User Roles
- ADMIN
- STUDENT

## Database
MySQL database: `securityjwt_db`

## Project Structure
The project follows a layered architecture:
- config
- controller
- dto
- entity
- repository
- security
- service

## Testing
API testing is performed using Thunder Client.

Screenshots are available in the `screenshot-proof` folder.

## Security
- BCrypt password hashing
- JWT-based authentication
- Stateless session management
- Role-based access control
- JWT secret provided through an environment variable


