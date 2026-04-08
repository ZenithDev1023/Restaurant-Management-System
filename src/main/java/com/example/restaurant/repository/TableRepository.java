package com.example.restaurant.repository;

import java.util.Optional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.restaurant.model.entity.Order;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.entity.Table;
import com.example.restaurant.model.enums.TableStatus;

@Repository
public interface TableRepository extends JpaRepository<Table, Long> {

    Optional<Table> findByTableNumber(int tableNumber);
    Optional<Table> findByXAndYPosition(int xPosition, int yPosition);
    Optional<Table> findByOrderAndServer(Order currentOrder, Staff currentServer);

    List<Table> findByStatus(TableStatus status);

    Table updateTable(Table updatedTable);

    void deleteByTableNumber(int tableNumber);
    void deleteByXAndYPosition(int xPosition, int yPosition);

    boolean existsByTableNumber(int tableNumber);
    boolean existsByXAndYPosition(int xPosition, int yPosition);

}
