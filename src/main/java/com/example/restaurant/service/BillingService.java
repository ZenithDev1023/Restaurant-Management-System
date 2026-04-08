package com.example.restaurant.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.restaurant.repository.MenuItemRepository;
import com.example.restaurant.repository.OrderRepository;
import com.example.restaurant.repository.PaymentRepository;

@Service
public class BillingService {

    private OrderRepository orderRepository;
    private PaymentRepository paymentRepository;
    private MenuItemRepository menuItemRepository;

    @Autowired
    public BillingService(OrderRepository orderRepository, PaymentRepository paymentRepository, MenuItemRepository menuItemRepository) {
        this.orderRepository = orderRepository;
        this.paymentRepository = paymentRepository;
        this.menuItemRepository = menuItemRepository;
    }
    


}
