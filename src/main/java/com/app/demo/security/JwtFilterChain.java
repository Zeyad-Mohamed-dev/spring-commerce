package com.app.demo.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;

import com.app.demo.services.CustomerDetailsService;
import com.app.demo.services.JwtService;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtFilterChain extends OncePerRequestFilter{
    private final JwtService jwtService;
    private final CustomerDetailsService customerDetailsService;
    public JwtFilterChain(JwtService jwtService, CustomerDetailsService customerDetailsService) {
        this.jwtService = jwtService;
        this.customerDetailsService = customerDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        // TODO Auto-generated method stub
        String authHeader = request.getHeader("Authentication");
        if(authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
        }
        try {
        String token = authHeader.substring(7);
        Claims claims = jwtService.extractClaims(token);
        String email = jwtService.getTokenUsername(claims);
        UserDetails userDetails = customerDetailsService.loadUserByUsername(email);
        System.out.println("Token extracted at the filter is " + token);
        if(SecurityContextHolder.getContext().getAuthentication() == null) {
            if(jwtService.validateToken(token, email)) {
                UsernamePasswordAuthenticationToken authToken = 
                    new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authToken);    
            }
        }
    } catch (Exception exception) {
        System.out.println("Authentication failed: " + exception.getMessage());
    }
        filterChain.doFilter(request, response);
    }
    
}
