# Assignment 7 – Security Flow and Explanation

## 1. Introduction

This project implements authentication and role-based authorization using Spring Security and JSON Web Tokens (JWT).

There are two user roles in the application:

- ADMIN
- STUDENT

Users log in with their username and password. After successful login, the application generates a JWT that is used to access protected endpoints.

## 2. Login-to-Protected-Request Flow

### Text-Based Security Flow Diagram

```text
                    USER
                      |
                      v
             Enters username/password
                      |
                      v
             POST /api/auth/login
                      |
                      v
                AuthController
                      |
                      v
                 AuthService
                      |
                      v
          UserRepository (MySQL)
                      |
                      v
            BCrypt Password Check
                      |
                +-----+-----+
                |           |
             Invalid       Valid
                |           |
                v           v
           HTTP 401     JwtService
                        generates JWT
                            |
                            v
                    Token returned to user
                            |
                            v
                    User sends API request
                            |
                            v
                Authorization: Bearer token
                            |
                            v
                JwtAuthenticationFilter
                            |
                            v
                JwtService validates token
                   (signature and expiry)
                            |
                       +----+----+
                       |         |
                    Invalid     Valid
                       |         |
                       v         v
                   HTTP 401   Username and
                              role extracted
                                  |
                                  v
                         Spring Security checks
                              user role
                                  |
                           +------+------+
                           |             |
                         ADMIN        STUDENT
                           |             |
                           v             v
                    Admin Dashboard  Student Profile
                    HTTP 200         HTTP 200

                  Wrong role: HTTP 403
                  Missing token: HTTP 401
```

## 3. Explanation of the Flow

### Step 1 – User Login

The user submits their username and password through the login endpoint.

`POST /api/auth/login`

### Step 2 – Credential Verification

The AuthController sends the login details to AuthService.

AuthService retrieves the user from the MySQL database and checks the password using BCrypt.

### Step 3 – JWT Generation

If the credentials are correct, JwtService generates a signed JWT.

The token contains the username, role, issued time and expiration time.

### Step 4 – Token Returned to the User

The generated JWT is returned in the login response. The client uses this token for future protected requests.

### Step 5 – Sending a Protected Request

The client sends the token in the Authorization header.

Example:

`Authorization: Bearer <JWT_TOKEN>`

### Step 6 – JWT Validation

JwtAuthenticationFilter extracts the token and uses JwtService to validate it.

The signature and expiration time are checked before trusting the token.

### Step 7 – Role-Based Authorization

After successful authentication, Spring Security checks whether the user's role is allowed to access the requested endpoint.

- ADMIN can access `/api/admin/**`.
- STUDENT can access `/api/student/**`.

### Step 8 – Access Result

- HTTP 200: Request is successful.
- HTTP 401: Authentication is missing or invalid.
- HTTP 403: User is authenticated but does not have the required role.

## 4. Public and Protected Endpoints

### Public Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a student |
| POST | `/api/auth/login` | Login to the application |

These endpoints are accessible without a JWT.

### Protected Endpoints

| Method | Endpoint | Required Role |
|---|---|---|
| GET | `/api/admin/dashboard` | ADMIN |
| GET | `/api/student/profile` | STUDENT |

These endpoints require a valid JWT and the correct role.

## 5. Token Expiration

The application uses a token expiration time of 900000 milliseconds, which is 15 minutes.

After the token expires, it cannot be used to access protected endpoints. The user must log in again to receive a new token.

## 6. Signature Validation

The JWT is signed using a secret key.

When a client sends a token, the application verifies its signature. If the token has been modified or has an invalid signature, validation fails.

The JWT payload is not encrypted by default. Therefore, sensitive information such as passwords should not be stored in it.

## 7. Refresh Token Risks

A refresh token can be used to obtain a new access token without asking the user to log in again.

This project does not implement refresh tokens.

If refresh tokens are added in the future, they must be stored securely, rotated when used and protected against theft and replay. A stolen refresh token could allow an attacker to continue obtaining access tokens.

## 8. Stateless Authentication

The project uses stateless session management.

The server does not maintain a login session for every user. Instead, the client sends the JWT with each protected request.

