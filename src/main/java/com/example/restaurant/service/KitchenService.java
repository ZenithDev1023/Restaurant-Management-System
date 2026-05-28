package com.example.restaurant.service;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import com.example.restaurant.model.entity.Order;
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
    

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER'")
    public List<Order> getAllKitchenOrders() {
        return orderRepository.findAll();
    }
}
