package com.example.restaurant.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.example.restaurant.service.BillingService;

@Controller
public class PaymentController {
    
    private BillingService billingService;

    @Autowired
    public PaymentController(BillingService billingService) {
        this.billingService = billingService;
    }
}
