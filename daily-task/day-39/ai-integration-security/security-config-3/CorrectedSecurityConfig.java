@Configuration
@EnableWebSecurity
public class CorrectedSecurityConfig {
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/public/**").permitAll()
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                .requestMatchers("/api/attendance/**").hasAnyRole("FACULTY", "STUDENT", "ADMIN")
                .anyRequest().denyAll()
            )
            .build();
    }
}
