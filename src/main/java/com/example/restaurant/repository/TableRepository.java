package com.example.restaurant.repository;

import java.util.Optional;
import java.util.List;

import org.hibernate.mapping.Table;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.restaurant.model.entity.Order;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.entity.TableEntity;
import com.example.restaurant.model.enums.TableStatus;

@Repository
public interface TableRepository extends JpaRepository<TableEntity, Long> {

    Optional<TableEntity> findByTableNumber(int tableNumber);

    List<TableEntity> findByStatus(TableStatus status);



    // Order service
    Order findTableByCurrentOrder(Order order);
    List<TableEntity> findByCurrentServer(Staff server);
    List<Order> findOrdersByTableNumber(Long tableNumber);





    void deleteByTableNumber(int tableNumber);

    boolean existsByTableNumber(int tableNumber);
}
