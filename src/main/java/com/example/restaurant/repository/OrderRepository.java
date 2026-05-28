package com.example.restaurant.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.restaurant.model.entity.MenuItem;
import com.example.restaurant.model.entity.Order;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.entity.TableEntity;
import com.example.restaurant.model.enums.OrderStatus;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findByOrderNumber(String orderNumber);

    void deleteByOrderNumber(String orderNumber);

    boolean existsByOrderNumber(String orderNumber);
    boolean existsByTable(TableEntity table);
    boolean existsByItems(List<Order> items);
 
    List<Order> findByTable(TableEntity table);
    List<Order> findByServer(Staff server);
    List<Order> findByItems(List<MenuItem> items);
    List<Order> findByStatus(OrderStatus status);
}
