package com.bryan.crud.mantenimiento.seguridad;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SeguridadConfig {

    private final JwtFiltroAutenticacion jwtAuthFilter;
    private final UserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .authorizeHttpRequests(auth -> auth

                        // 1. RUTAS PÚBLICAS (Login y archivos estáticos)
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/", "/*.html", "/css/**", "/js/**", "/images/**", "/favicon.ico").permitAll()

                        // 2. Gestión de usuarios: solo ADMINISTRADOR
                        .requestMatchers("/api/usuarios/**").hasAuthority("ADMINISTRADOR")

                        // 3. DELETE en toda la API: solo ADMINISTRADOR
                        .requestMatchers(HttpMethod.DELETE, "/api/**").hasAuthority("ADMINISTRADOR")

                        // 4. POST y PUT motores y áreas: ADMINISTRADOR y SUPERVISOR
                        .requestMatchers(HttpMethod.POST, "/api/motores/**", "/api/areas/**")
                        .hasAnyAuthority("ADMINISTRADOR", "SUPERVISOR")
                        .requestMatchers(HttpMethod.PUT, "/api/motores/**", "/api/areas/**")
                        .hasAnyAuthority("ADMINISTRADOR", "SUPERVISOR")

                        // 5. POST megados y vibraciones: ADMINISTRADOR, SUPERVISOR y TECNICO
                        .requestMatchers(HttpMethod.POST, "/api/megados/**", "/api/vibraciones/**")
                        .hasAnyAuthority("ADMINISTRADOR", "SUPERVISOR", "TECNICO")
                        .requestMatchers(HttpMethod.PUT, "/api/megados/**", "/api/vibraciones/**")
                        .hasAnyAuthority("ADMINISTRADOR", "SUPERVISOR")

                        // 6. POST y PUT mantenimientos y variadores: ADMINISTRADOR y SUPERVISOR
                        .requestMatchers(HttpMethod.POST, "/api/mantenimientos/**", "/api/variadores/**")
                        .hasAnyAuthority("ADMINISTRADOR", "SUPERVISOR")
                        .requestMatchers(HttpMethod.PUT, "/api/mantenimientos/**", "/api/variadores/**")
                        .hasAnyAuthority("ADMINISTRADOR", "SUPERVISOR")

                        // 7. Cualquier otra petición: autenticados
                        .anyRequest().authenticated()
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authenticationProvider(authenticationProvider())
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:8080"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("Authorization", "Content-Type"));
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        // Spring Security 6.5+: constructor vacío + setters
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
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