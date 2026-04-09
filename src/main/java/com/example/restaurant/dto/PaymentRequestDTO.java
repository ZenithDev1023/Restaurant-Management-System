package com.example.restaurant.dto;



import org.antlr.v4.runtime.misc.NotNull;

import com.example.restaurant.model.enums.PaymentMethod;


import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
@Builder
public class PaymentRequestDTO {

    @NotNull
    private double amount;

    @NotNull
    private PaymentMethod method;

    @NotNull
    private double tipAmount;
    
}
