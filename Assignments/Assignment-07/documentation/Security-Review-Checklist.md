# Assignment 7 – Security Review Checklist

## 1. Introduction

This document reviews the security implementation of the Spring Security and JWT application.

The application includes JWT authentication, BCrypt password hashing, stateless session management and role-based authorization.

The following points identify possible security weaknesses and improvements.

## 2. Security Review

### 1. No Refresh Token Implementation

**Observation:** The application generates access tokens with a 15-minute expiration but does not implement a refresh-token mechanism.

**Possible Risk:** Users must log in again after their access token expires.

**Recommended Improvement:** Implement a secure refresh-token mechanism with token rotation and revocation.

### 2. No Token Revocation or Logout Mechanism

**Observation:** The application does not maintain a token revocation list or implement server-side token invalidation.

**Possible Risk:** A stolen JWT may remain usable until it expires.

**Recommended Improvement:** Implement token revocation or another suitable logout strategy. Keep access-token lifetimes short.

### 3. Sample Credentials in Source Code

**Observation:** The DataInitializer class contains sample ADMIN and STUDENT credentials.

**Possible Risk:** If these credentials are used outside development, unauthorized users may gain access.

**Recommended Improvement:** Use test-only credentials during development. In production, create administrator accounts securely and store credentials outside source code.

### 4. No Rate Limiting

**Observation:** The login endpoint does not have rate limiting.

**Possible Risk:** An attacker may repeatedly send login requests to guess passwords.

**Recommended Improvement:** Add rate limiting to login requests and monitor repeated failed attempts.

### 5. No Account Lockout or Login Attempt Control

**Observation:** The application does not implement account lockout or login attempt throttling.

**Possible Risk:** Repeated password-guessing attempts may continue without additional restrictions.

**Recommended Improvement:** Add temporary account lockout or progressive delays after repeated failed login attempts.

### 6. HTTPS Is Not Configured in the Current Development Setup

**Observation:** The application is tested locally using HTTP.

**Possible Risk:** Without HTTPS, authentication credentials and tokens could be exposed while travelling over an untrusted network.

**Recommended Improvement:** Configure HTTPS for deployment and avoid sending credentials or tokens over plain HTTP.

### 7. Limited Input Validation

**Observation:** Registration currently checks that username and password are not blank.

**Possible Risk:** Weak passwords or unsuitable usernames may be accepted.

**Recommended Improvement:** Add password-strength requirements and suitable username validation.

### 8. Role Information Inside JWT

**Observation:** The user's role is included in the JWT when the token is generated.

**Possible Risk:** If an administrator changes a user's role in the database, an already issued token may continue to contain the old role until it expires.

**Recommended Improvement:** Use short token lifetimes and consider checking current user permissions when immediate role changes must take effect.

### 9. Duplicate Username Error Handling

**Observation:** The UserService currently throws a general RuntimeException when a username already exists.

**Possible Risk:** The API may return an internal server error instead of a suitable client error.

**Recommended Improvement:** Return HTTP 409 Conflict for duplicate usernames using proper exception handling.

### 10. CSRF Configuration

**Observation:** CSRF protection is disabled in the current SecurityConfig.

**Possible Risk:** This configuration may be unsafe if authentication is later changed to use automatically sent cookies.

**Recommended Improvement:** For the current stateless Bearer-token API, disabling CSRF can be appropriate. Reconsider CSRF protection if cookie-based authentication is introduced.

## 3. Conclusion

The project demonstrates the basic implementation of JWT authentication and role-based authorization.

However, additional security controls such as refresh-token handling, token revocation, rate limiting, stronger input validation and HTTPS should be considered before using the application in a production environment.