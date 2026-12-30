# Day 39 – AI Integration (Security)

## Objective

Review AI-generated Spring Security configurations, identify security vulnerabilities, understand why they are dangerous, and provide corrected configurations.

## Project Structure

```text
day-39-ai-integration-security/
├── security-config-1/
│   ├── OriginalSecurityConfig.java
│   └── CorrectedSecurityConfig.java
├── security-config-2/
│   ├── OriginalSecurityConfig.java
│   └── CorrectedSecurityConfig.java
├── security-config-3/
│   ├── OriginalSecurityConfig.java
│   └── CorrectedSecurityConfig.java
├── Flaw-Hunt-Report.md
└── README.md
```

## Configurations Reviewed

### Configuration 1 – Authorization and CSRF

Identified issues:
- Broad `permitAll()` access to API endpoints.
- CSRF protection disabled without proper justification.

Corrections:
- Permit only public endpoints.
- Require authentication for protected endpoints.
- Apply role-based authorization where required.
- Use stateless session management for a stateless API.

### Configuration 2 – JWT Security

Identified issues:
- Hard-coded JWT signing secret.
- Missing token expiration.
- JWT token printed in application logs.

Corrections:
- Store the signing secret securely in environment variables or configuration.
- Use a sufficiently strong cryptographically random key.
- Set token expiration.
- Never log access or refresh tokens.

### Configuration 3 – Role-Based Access and Ownership

Identified issues:
- Incorrect role authorization for admin endpoints.
- Missing resource ownership checks.
- Broad `permitAll()` access.

Corrections:
- Apply the correct ADMIN role restriction.
- Authenticate protected endpoints.
- Verify resource ownership in the service layer.
- Deny access by default where appropriate.

## Testing and Verification

This assignment focuses on reviewing and correcting security configurations.

Verification includes:
1. Checking public and protected endpoint access.
2. Verifying role-based authorization.
3. Checking JWT secret management and expiration.
4. Ensuring tokens are not exposed in logs.
5. Confirming that users cannot access resources they do not own.

## Conclusion

Completed a security review of three illustrative Spring Security configurations, identified common authentication and authorization vulnerabilities, and documented appropriate corrections following security best practices.