package com.rutika.ecommerce.security;

import jakarta.servlet.FilterChain;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.io.IOException;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	@Autowired
	private JwtService jwtService;
	
	@Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        System.out.println("🔥 JWT FILTER STARTED");
        
        String path = request.getRequestURI();

        if (path.equals("/users/login")
                || path.equals("/users/register")
                || path.startsWith("/swagger-ui")
                || path.startsWith("/v3/api-docs")
        	    || path.equals("/email/test")) {

            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader("Authorization");
        
        System.out.println("PATH : " + request.getRequestURI());

        System.out.println("AUTH HEADER : " + authHeader);

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        System.out.println("TOKEN: " + token);
        
        String email = jwtService.extractEmail(token);
        
        String role = jwtService.extractRole(token);

        System.out.println("ROLE: " + role);

        System.out.println("EMAIL: " + email);

        // 🔥 IMPORTANT FIX (THIS WAS MISSING)
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        email,
                        null,
                        List.of(
                                new SimpleGrantedAuthority(
                                        "ROLE_" + role
                                )
                        )
                );

        SecurityContextHolder.getContext().setAuthentication(auth);

        filterChain.doFilter(request, response);
    }
}