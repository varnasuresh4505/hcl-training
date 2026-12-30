@Configuration
@EnableWebSecurity
public class OriginalSecurityConfig {
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
            .csrf(csrf -> csrf.disable()) // Flaw:disabled without explaining the API authentication model.
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/**").permitAll() //Flaw: every API endpoint is public.
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults())
            .build();
    }
}
