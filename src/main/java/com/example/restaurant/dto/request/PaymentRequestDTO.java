package com.example.restaurant.dto.request;


import com.example.restaurant.model.enums.PaymentMethod;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class PaymentRequestDTO {

    @NotNull
    private Long orderId;

    @NotNull
    private double amount;

    @NotNull
    private PaymentMethod method;

    private double tipAmount;
    
}
