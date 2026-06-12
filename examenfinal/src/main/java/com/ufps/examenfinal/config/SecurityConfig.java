package com.ufps.examenfinal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf
                // Deshabilitar CSRF solo para endpoints de API REST
                .ignoringRequestMatchers("/api/**", "/h2-console/**")
            )
            .headers(h -> h.frameOptions(f -> f.disable())) // para consola H2
            .authorizeHttpRequests(auth -> auth
                // Consola H2 libre
                .requestMatchers("/h2-console/**").permitAll()

                // ── Módulo 1: Mensajes ──────────────────────────
                .requestMatchers("/api/mensajes/**").authenticated()

                // ── Módulo 2: Solicitudes ───────────────────────
                .requestMatchers(HttpMethod.GET,  "/api/solicitudes").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT,  "/api/solicitudes/*/aprobar").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT,  "/api/solicitudes/*/rechazar").hasRole("ADMIN")
                .requestMatchers("/api/solicitudes/**").authenticated()

                // ── Módulo 3: Panel visual ──────────────────────
                .requestMatchers("/admin/**").hasRole("ADMIN")

                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            )
            .httpBasic(Customizer.withDefaults()); // permite autenticación básica para tests

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
