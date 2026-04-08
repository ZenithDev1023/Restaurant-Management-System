package com.example.restaurant.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.restaurant.model.entity.Order;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.entity.Table;
import com.example.restaurant.model.enums.OrderStatus;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findByOrderId(String orderId);

    void deleteByOrderId(String orderId);
    void deleteByTable(Table table);
    void deleteByStaff(Staff staff);
    void deleteByItems(List<Order> items);
    void deleteByStatus(OrderStatus status);

    boolean existsByOrderId(String orderId);
    boolean existsByTable(Table table);
    boolean existsByStaff(Staff staff);
    boolean existsByItems(List<Order> items);
    boolean existsByStatus(OrderStatus status);

    List<Order> findByTable(Table table);
    List<Order> findByStaff(Staff staff);
    List<Order> findByItems(List<Order> items);
    List<Order> findByStatus(OrderStatus status);
}
