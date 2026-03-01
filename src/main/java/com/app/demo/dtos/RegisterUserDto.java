package com.app.demo.dtos;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterUserDto {
    @NotBlank(message = "email should be not blank")
    @Email(message = "email should be a valid email address")
    private String email;
    @NotBlank(message = "password should be not blank")
    @Length(min = 8, message = "password should be at least 8 characters long")
    private String password;
    @NotBlank(message = "name should not be blank")
    private String username;
    private String phone;
    private String address;
}
