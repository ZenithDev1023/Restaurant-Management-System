package com.example.restaurant.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.restaurant.repository.OrderRepository;
import com.example.restaurant.repository.ReportRepository;

@Service
public class KitchenService {

    private OrderRepository orderRepository;
    private ReportRepository reportRepository;

    @Autowired
    public KitchenService(OrderRepository orderRepository, ReportRepository reportRepository) {
        this.orderRepository = orderRepository;
        this.reportRepository = reportRepository;
    }
    
}
