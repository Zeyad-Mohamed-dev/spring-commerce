package com.app.demo.controllers;


import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.demo.dtos.LoginUserDto;
import com.app.demo.dtos.RegisterUserDto;
import com.app.demo.dtos.UserDto;
import com.app.demo.exceptions.UserNotFoundException;
import com.app.demo.services.CustomerDetailsService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/auth")
public class AuthenticationController {
    private final CustomerDetailsService userService;
    public AuthenticationController(CustomerDetailsService userService) {
        this.userService = userService;
    }
    @GetMapping("/public")
    public String getMethodName() {
        return "Received parameter: ";
    }
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid RegisterUserDto registerUserDto) {
        try {
            UserDto userDto = userService.registerUser(registerUserDto);
            return ResponseEntity.ok(userDto);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> authenticate(@RequestBody LoginUserDto loginUserDto) {
        System.out.println("Received login request for email: " + loginUserDto.getEmai());
        try {
            String token = userService.authenticateUser(loginUserDto);
            ResponseCookie cookie = ResponseCookie.from("token", token)

        .httpOnly(true)
        .secure(false)
        .path("/")
        .maxAge(86400)
        .sameSite("Strict")
        .build();
        return ResponseEntity.ok().header(HttpHeaders.SET_COOKIE, cookie.toString()).body("Login successful");
        }catch (BadCredentialsException | UserNotFoundException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }    
}
