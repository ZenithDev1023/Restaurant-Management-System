package com.example.restaurant.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import com.example.restaurant.dto.request.OrderRequestDTO;
import com.example.restaurant.model.entity.MenuItem;
import com.example.restaurant.model.entity.Order;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.entity.TableEntity;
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


    @Transactional
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public Order createOrder(OrderRequestDTO orderRequest) {

        Order order = new Order();

        order.setId(orderRequest.getId());
        order.setItems(orderRequest.getItems());
        order.setServer(orderRequest.getServer());
        order.setStatus(orderRequest.getStatus());
        order.setCreatedAt(orderRequest.getCreatedAt());
        
        return orderRepository.save(order);

    }


    @Transactional
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public Order updateOrder(Order updatedOrder) {
        Order order = orderRepository
            .findById(updatedOrder.getId())
            .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setId(updatedOrder.getId());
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




    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public List<Order> getAllCurrentOrders() {
        return orderRepository.findAll();
    }
    

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public Optional<Order> getByOrderNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public List<Order> getByTable(TableEntity table) {
        return orderRepository.findByTable(table);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public List<Order> getOrdersByServer(Staff server) {
        return orderRepository.findByServer(server);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public List<Order> getByItems(List<MenuItem> items) {
        return orderRepository.findByItems(items);
    }



    @Transactional
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public boolean existsByOrderNumber(String orderNumber) {
        return orderRepository.existsByOrderNumber(orderNumber);
    }

    @Transactional
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public boolean existsByTable(TableEntity table) {
        return orderRepository.existsByTable(table);
    }


    @Transactional
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public boolean existsByItems(List<Order> items) {
        return orderRepository.existsByItems(items);
    }



    @Transactional
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public void deleteByOrderNumber(String orderNumber) {
        orderRepository.deleteByOrderNumber(orderNumber);
    }



    // TableRepository

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public List<Order> getOrdersByTableNumber(Long tableNumber) {
        return tableRepository.findOrdersByTableNumber(tableNumber);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public Order getTableByCurrentOrder(Order currentOrder) {
        return tableRepository.findTableByCurrentOrder(currentOrder);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public List<TableEntity> getTablesByServer(Staff server) {
        return tableRepository.findByCurrentServer(server);
    }



    // MenuItem Repository

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public List<Order> getOrderByIngredients(Set<String> ingredients) {
        return menuItemRepository.findByIngredients(ingredients);

    }

}
