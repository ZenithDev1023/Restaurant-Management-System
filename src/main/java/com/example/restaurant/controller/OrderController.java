package com.example.restaurant.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.restaurant.model.entity.MenuItem;
import com.example.restaurant.model.entity.Order;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.entity.TableEntity;
import com.example.restaurant.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    
    
    @GetMapping("/orders")
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public ResponseEntity<List<Order>> getAllCurrentOrders() {
        List<Order> orders = orderService.getAllCurrentOrders();   

        if (orders != null) {
            return ResponseEntity.ok(orders);
        }

        return ResponseEntity.badRequest().body(orders);
    }


    @GetMapping("/order/{number}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public ResponseEntity<Optional<Order>> getByOrderNumber(@PathVariable String number) {
        Optional<Order> orders = orderService.getByOrderNumber(number);

        if (orders != null) {
            return ResponseEntity.ok(orders);
        }

        return ResponseEntity.badRequest().body(orders);
    }


    @GetMapping("/order/{table}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public ResponseEntity<List<Order>> getByTable(@PathVariable TableEntity table) {
        List<Order> orders = orderService.getByTable(table);

        if (orders != null) {
            return ResponseEntity.ok(orders);
        }

        return ResponseEntity.badRequest().body(orders);
    }

    @GetMapping("/order/{server}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public ResponseEntity<List<Order>> getOrdersByServer(@PathVariable Staff server) {
        List<Order> orders = orderService.getOrdersByServer(server);

        if (orders != null) {
            return ResponseEntity.ok(orders);
        }

        return ResponseEntity.badRequest().body(orders);
    }


    @GetMapping("/order/{items}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PM', 'MANAGER', 'STAFF')")
    public ResponseEntity<List<Order>> getByItems(List<MenuItem> items) {
        List<Order> orders = orderService.getByItems(items);

        if (items != null) {
            return ResponseEntity.ok(orders);
        }

        return ResponseEntity.badRequest().body(orders);
    }

}
