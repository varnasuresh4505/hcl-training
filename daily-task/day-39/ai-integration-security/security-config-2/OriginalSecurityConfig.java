@Configuration
public class OriginalSecurityConfig {
    // Flaw:predictable, hard-coded signing key.
    private static final String JWT_SECRET = "secret";

    String createToken(String username) {
        // Flaw:no expiration claim.
        return Jwts.builder()
            .subject(username)
            .signWith(Keys.hmacShaKeyFor(JWT_SECRET.getBytes()))
            .compact();
    }

    void logToken(String token) {
        // Flaw:bearer tokens are sensitive credentials and must not be logged.
        System.out.println("Generated JWT: " + token);
    }
}
