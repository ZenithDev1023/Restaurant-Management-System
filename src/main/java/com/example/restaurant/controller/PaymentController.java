package com.example.restaurant.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.restaurant.service.BillingService;

@Controller
@RequestMapping("/payment")
public class PaymentController {
    
    private BillingService billingService;

    @Autowired
    public PaymentController(BillingService billingService) {
        this.billingService = billingService;
    }
}
