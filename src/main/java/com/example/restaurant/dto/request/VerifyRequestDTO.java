package com.example.restaurant.dto.request;

import lombok.Data;
import lombok.Getter;

@Data
public class VerifyRequestDTO {

    private String email;
    private String verificationCode;
    
}
