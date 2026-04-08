package com.example.restaurant.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import com.example.restaurant.model.entity.Order;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.entity.Table;
import com.example.restaurant.model.enums.OrderStatus;
import com.example.restaurant.repository.MenuItemRepository;
import com.example.restaurant.repository.OrderRepository;
import com.example.restaurant.repository.TableRepository;



@Service
public class OrderService {

    private OrderRepository orderRepository;
    private TableRepository tableRepository;
    private MenuItemRepository menuItemRepository;

    @Autowired
    public OrderService(OrderRepository orderRepository, TableRepository tableRepository, MenuItemRepository menuItemRepository) {
        this.orderRepository = orderRepository;
        this.tableRepository = tableRepository;
        this.menuItemRepository = menuItemRepository;
    }
    

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public Optional<Order> getByOrderId(String orderId) {
        return orderRepository.findByOrderId(orderId);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public List<Order> getByTable(Table table) {
        return orderRepository.findByTable(table);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public List<Order> getByStaff(Staff staff) {
        return orderRepository.findByStaff(staff);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public List<Order> getByItems(List<Order> items) {
        return orderRepository.findByItems(items);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public List<Order> getByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status);
    }


    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public Order updateOrder(Order updatedOrder) {
        Order order = orderRepository
            .findByOrderId(updatedOrder.getOrderId())
            .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setOrderId(updatedOrder.getOrderId());
        order.setTable(updatedOrder.getTable());
        order.setServer(updatedOrder.getServer());
        order.setItems(updatedOrder.getItems());
        order.setStatus(updatedOrder.getStatus());
        order.setCreatedAt(updatedOrder.getCreatedAt());
        order.setReadyAt(updatedOrder.getReadyAt());
        order.setServedAt(updatedOrder.getServedAt());
        order.setModifiers(updatedOrder.getModifiers());

        return order;
    }


    @Transactional
    @PreAuthorize("hasRole('WORKER')")
    public boolean existsByOrderId(String orderId) {
        return orderRepository.existsByOrderId(orderId);
    }

    @Transactional
    @PreAuthorize("hasRole('WORKER')")
    public boolean existsByTable(Table table) {
        return orderRepository.existsByTable(table);
    }

    @Transactional
    @PreAuthorize("hasRole('WORKER')")
    public boolean existsByStaff(Staff staff) {
        return orderRepository.existsByStaff(staff);
    }

    @Transactional
    @PreAuthorize("hasRole('WORKER')")
    public boolean existsByItems(List<Order> items) {
        return orderRepository.existsByItems(items);
    }

    @Transactional
    @PreAuthorize("hasRole('WORKER')")
    public boolean existsByStatus(OrderStatus status) {
        return orderRepository.existsByStatus(status);
    }


    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByOrderId(String orderId) {
        orderRepository.deleteByOrderId(orderId);
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByTable(Table table) {
        orderRepository.deleteByTable(table);
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByStaff(Staff staff) {
        orderRepository.deleteByStaff(staff);
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByItems(List<Order> items) {
        orderRepository.deleteByItems(items);
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByStatus(OrderStatus status) {
        orderRepository.deleteByStatus(status);
    }
}
