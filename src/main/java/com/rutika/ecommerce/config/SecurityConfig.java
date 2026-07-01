package com.rutika.ecommerce.config;

import com.rutika.ecommerce.security.JwtAuthenticationFilter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    // constructor injection
    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(AbstractHttpConfigurer::disable)

            .authorizeHttpRequests(auth -> auth
                // public endpoints
            		.requestMatchers(
            			    "/auth/**",
            			    "/users/login",
            			    "/users/register",

            			    "/swagger-ui/**",
            			    "/swagger-ui.html",
            			    "/v3/api-docs/**",
            			    
            			    "/email/test"
            			    
            			).permitAll()
            		
                // protected endpoints
                .requestMatchers("/admin/**")
                .hasRole("ADMIN")

                .requestMatchers("/products/**")
                .hasAnyRole("USER", "ADMIN")
                
                .requestMatchers("/cart/**")
                .hasAnyRole("USER", "ADMIN")
                
                .requestMatchers("/order/**")
                .hasAnyRole("USER", "ADMIN")
                
                .requestMatchers("/wishlist/**")
                .hasAnyRole("USER", "ADMIN")
                
                .requestMatchers("/payment/**")
                .hasAnyRole("USER", "ADMIN")
                
                .requestMatchers("/review/**")
                .hasAnyRole("USER", "ADMIN")


                .anyRequest()
                .authenticated()
            
            )

            .addFilterBefore(jwtAuthenticationFilter,
                    UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}