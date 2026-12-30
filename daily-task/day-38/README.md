# Day 38 – JWT Authentication

## Objective

This project demonstrates JWT (JSON Web Token) based authentication using Spring Boot and Spring Security.
It implements login, access token generation, refresh token rotation, logout, token validation, and role-based authorization.


## Features Implemented

1. User authentication using username and password.
2. JWT access token generation.
3. JWT refresh token generation.
4. Custom JWT authentication filter using `OncePerRequestFilter`.
5. Access token expiration after 5 minutes.
6. Refresh token expiration after 7 days.
7. Refresh token rotation.
8. Logout using refresh token revocation.
9. Tampered and expired token rejection.
10. Role-based authorization for USER and ADMIN.
11. Stateless authentication using Spring Security.

## Demo User Credentials

| Username | Password | Role |
|---|---|---|
| user | User@123 | USER |
| admin | Admin@123 | ADMIN |

These accounts are configured in memory for this learning project. Passwords are encoded using BCrypt.

## API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/auth/login` | Authenticate user and generate tokens |
| POST | `/auth/refresh` | Generate a new token pair using a valid refresh token |
| POST | `/auth/logout` | Revoke the refresh token |
| GET | `/api/secure/profile` | Access a protected resource |
| GET | `/api/admin/dashboard` | Access an ADMIN-only resource |

## JWT Token Configuration

| Token Type | Expiration |
|---|---|
| Access Token | 5 minutes |
| Refresh Token | 7 days |


## Authentication Flow

1. The user sends login credentials to `/auth/login`.
2. Spring Security validates the username and password.
3. The application generates an access token and a refresh token.
4. The client sends the access token with protected API requests.
5. The JWT filter validates the token signature and expiration.
6. When the access token expires, the client uses `/auth/refresh`.
7. The application validates the refresh token and issues a replacement token pair.
8. The user can call `/auth/logout` to revoke the refresh token.

## Testing Using Thunder Client

### Test 1: Login

**Request:**

```http
POST http://localhost:8080/auth/login
```

Body:

```json
{
  "username": "user",
  "password": "User@123"
}
```

Expected result: `200 OK` with access and refresh tokens.

### Test 2: Access Protected API

**Request:**

```http
GET http://localhost:8080/api/secure/profile
```

Authorization: Bearer Token

Paste the access token received during login.

Expected result: `200 OK`.

### Test 3: Check ADMIN Authorization

Use the USER access token.

```http
GET http://localhost:8080/api/admin/dashboard
```

Expected result: `403 Forbidden`.

### Test 4: ADMIN Access

Login using:

- Username: `admin`
- Password: `Admin@123`

Use the generated access token to call:

```http
GET http://localhost:8080/api/admin/dashboard
```

Expected result: `200 OK`.

### Test 5: Refresh Token

**Request:**

```http
POST http://localhost:8080/auth/refresh
```

Body:

```json
{
  "refreshToken": "PASTE_REFRESH_TOKEN_HERE"
}
```

Expected result: `200 OK` with a new access token and refresh token.

The previous refresh token is revoked after successful rotation.

### Test 6: Logout

**Request:**

```http
POST http://localhost:8080/auth/logout
```

Body:

```json
{
  "refreshToken": "PASTE_CURRENT_REFRESH_TOKEN_HERE"
}
```

Expected result: `200 OK`.

Reusing the revoked refresh token should return `401 Unauthorized`.

### Test 7: Invalid Credentials

Try logging in with an incorrect password.

Expected result: `401 Unauthorized`.

### Test 8: Tampered Token

Modify one or more characters in a valid access token's signature and call the protected profile endpoint.

Expected result: `401 Unauthorized`.

### Test 9: Expired Access Token

Wait more than five minutes after login and call the protected profile endpoint using the old access token.

Expected result: `401 Unauthorized`.

## Conclusion

The Day 38 task demonstrates JWT-based authentication and authorization using Spring Boot. It covers token generation, validation, expiration, refresh token rotation, logout, and protection of REST API endpoints.