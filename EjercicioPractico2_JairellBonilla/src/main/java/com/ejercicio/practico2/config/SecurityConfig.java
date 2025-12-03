package com.ejercicio.practico2.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.*;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
public class SecurityConfig {

    private final CustomAuthSuccessHandler successHandler;

    public SecurityConfig(CustomAuthSuccessHandler successHandler) {
        this.successHandler = successHandler;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/css/**", "/js/**", "/images/**").permitAll()
                .requestMatchers("/", "/login").permitAll()
                // ADMIN: CRUD usuarios y roles
                .requestMatchers("/usuarios/**", "/roles/**").hasRole("ADMIN")
                // PROFESOR: reportes (consultas avanzadas)
                .requestMatchers("/reportes/**").hasRole("PROFESOR")
                // ESTUDIANTE: solo perfil
                .requestMatchers("/perfil/**").hasRole("ESTUDIANTE")
                // cualquier otra ruta requiere autenticación
                .anyRequest().authenticated()
        ).formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .successHandler(successHandler)
                .failureUrl("/login?error=true")
                .permitAll()
        ).logout(logout -> logout
                // Aceptar logout con GET /logout (para el <a href="/logout">)
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout", "GET"))
                .logoutSuccessUrl("/login?logout=true")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
        ).exceptionHandling(ex -> ex
                .accessDeniedPage("/acceso-denegado")
        );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // Para que funcione con los passwords '12345' del script
        return NoOpPasswordEncoder.getInstance();
    }
}
