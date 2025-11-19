package com.music_festival_system.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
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
@RequiredArgsConstructor
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        // публичные страницы
                        .requestMatchers(
                                "/", "/festivals", "/festivals/**",
                                "/news", "/news/**",
                                "/about", "/contact",
                                "/auth/login", "/auth/register",
                                "/css/**", "/js/**", "/images/**", "/webjars/**",
                                "/favicon.ico"
                        ).permitAll()

                        // USER
                        .requestMatchers("/user/**")
                        .hasAnyRole("USER", "MANAGER", "ADMIN")

                        // MANAGER
                        .requestMatchers("/manager/**")
                        .hasAnyRole("MANAGER", "ADMIN")

                        // ADMIN
                        .requestMatchers("/admin/**")
                        .hasRole("ADMIN")

                        // Остальное — только авторизованные
                        .anyRequest().authenticated()
                )

                // подключение userDetailsService
                .userDetailsService(userDetailsService)

                // Форма логина
                .formLogin(login -> login
                        .loginPage("/auth/login")              // страница логина
                        .loginProcessingUrl("/auth/login")     // отправка формы
                        .defaultSuccessUrl("/", false)          // куда после входа
                        .failureUrl("/auth/login?error=true")   // ошибка
                        .permitAll()
                )

                // Logout
                .logout(logout -> logout
                        .logoutUrl("/auth/logout")
                        .logoutSuccessUrl("/")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
