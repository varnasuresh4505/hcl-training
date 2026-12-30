@Configuration
@EnableWebSecurity
public class OriginalSecurityConfig {
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/admin/**").hasRole("USER") // Flaw:wrong role for admin endpoints.
                .requestMatchers("/api/attendance/**").authenticated() // Flaw:authentication alone does not prove ownership.
                .anyRequest().permitAll() // Flaw:everything else is public by default.
            )
            .build();
    }
}
