
package com.apiadopcion.adopciones_api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            ProblemDetailsSecurityHandlers problemHandlers)
            throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        // Swagger y H2 públicos durante desarrollo
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/v3/api-docs/**",
                                "/h2-console/**",
                                "/actuator/health",
                                "/actuator/info",
                                "/actuator/metrics",
                                "/actuator/metrics/**"
                        ).permitAll()

                        // Consultas públicas
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/mascotas/**",
                                "/api/tipos-mascota/**"
                        ).permitAll()

                        // Registro público
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/usuarios"
                        ).permitAll()

                        // Los demás endpoints requieren autenticación
                        .anyRequest().authenticated()
                )

                // Errores personalizados
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(problemHandlers)
                        .accessDeniedHandler(problemHandlers)
                )

                // Basic Authentication
                .httpBasic(basic -> basic
                        .authenticationEntryPoint(problemHandlers)
                )



                // API sin sesiones
                .sessionManagement(session -> session
                        .sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                // API REST sin CSRF
                .csrf(AbstractHttpConfigurer::disable)

                // H2 Console
                .headers(headers -> headers
                        .frameOptions(frame -> frame.sameOrigin())
                );

        return http.build();
    }
}
