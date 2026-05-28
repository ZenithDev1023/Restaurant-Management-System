package com.example.restaurant.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Data;
import lombok.Getter;


import com.example.restaurant.model.enums.Role;


@Data
@Getter
public class SignupRequestDTO {
    
    @NotBlank(message = "Username is required")
    @Size(min = 1, max = 255, message = "Username must be between 1 and 255 characters")
    private String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 255, message = "Password must be between 1 and 255 characters")
    private String password;

    private Role role = Role.USER;

}
