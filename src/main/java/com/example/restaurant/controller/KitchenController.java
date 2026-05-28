package com.example.restaurant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.restaurant.model.entity.Order;
import com.example.restaurant.service.KitchenService;

@RestController
@RequestMapping("/api/kitchen")
public class KitchenController {

    private KitchenService kitchenService;

    @Autowired
    public KitchenController(KitchenService kitchenService) {
        this.kitchenService = kitchenService;
    }

    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('ADMIN','PM', 'MANAGER')")
    public List<Order> getAllOrders() {
        return kitchenService.getAllKitchenOrders();
    }

    
}
