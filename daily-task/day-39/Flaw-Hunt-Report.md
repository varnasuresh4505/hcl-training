# Day 39 – Flaw Hunt Report

## Scope
Daily Hands-on Task only: review three illustrative AI-generated Spring Security configurations, identify planted flaws, and document safer corrections.

**Important:** These are sample practice configurations created for this exercise. They are not the trainer's original configurations. Update this report after reviewing the trainer-provided files.

## Configuration 1 – Public API access

| Planted flaw | Why it is dangerous | Correction |
|---|---|---|
| `requestMatchers("/api/**").permitAll()` | Makes all API endpoints accessible without authentication, including potentially sensitive operations. | Permit only explicitly public paths; require authentication and roles for protected paths. |
| CSRF disabled without explanation | Disabling CSRF in a browser/session application can expose users to cross-site request forgery. | Decide based on the authentication mechanism. For a stateless API using Bearer tokens in the Authorization header, disabling CSRF can be appropriate; cookie/session authentication usually requires CSRF protection. |

## Configuration 2 – JWT secret and token handling

| Planted flaw | Why it is dangerous | Correction |
|---|---|---|
| Hard-coded predictable signing key | Anyone who obtains the source can forge tokens; a weak key may be rejected or cryptographically unsafe. | Load a strong, randomly generated secret from secure configuration or a secret manager. |
| No token expiration | A stolen token may remain valid indefinitely. | Add an explicit expiration claim and validate it on every request. |
| JWT printed in logs | Logs may be accessible to more people/systems than the token store; a logged bearer token can be replayed. | Never log tokens, passwords, Authorization headers, or signing keys. Log safe metadata only. |

## Configuration 3 – Role and ownership authorization

| Planted flaw | Why it is dangerous | Correction |
|---|---|---|
| Admin endpoint checks `hasRole("USER")` | A normal user is granted access to an admin route, while legitimate admins may be blocked. | Use the correct role, such as `hasRole("ADMIN")`. |
| Attendance routes require only authentication | Any authenticated user might attempt to access another person's attendance by changing an ID (IDOR/Broken Object Level Authorization). | Add server-side ownership checks in the service layer for every read/update operation. |
| `anyRequest().permitAll()` | Unmatched routes become public by default. | Prefer deny-by-default (`denyAll()`) after explicitly declaring public and protected routes. |


## Conclusion

AI-generated security code must be reviewed before use. Authorization should follow least privilege and deny-by-default principles. Authentication confirms who the caller is; authorization must additionally verify what that caller is allowed to access, including ownership of individual records.
