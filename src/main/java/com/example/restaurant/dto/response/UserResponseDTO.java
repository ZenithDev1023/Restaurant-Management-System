package com.example.restaurant.dto.response;


import com.example.restaurant.model.enums.Role;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponseDTO {

    private Long id;
    private String username;
    private String email;
    private String password;
    private Role role;
    private String message;
    
}
