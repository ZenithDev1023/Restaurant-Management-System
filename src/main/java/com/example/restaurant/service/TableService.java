package com.example.restaurant.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.restaurant.model.entity.Order;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.entity.TableEntity;
import com.example.restaurant.model.enums.TableStatus;
import com.example.restaurant.repository.ReservationRepository;
import com.example.restaurant.repository.TableRepository;



@Service
public class TableService {

    private TableRepository tableRepository;
    private ReservationRepository reservationRepository;

    @Autowired
    public TableService(TableRepository tableRepository, ReservationRepository reservationRepository) {
        this.tableRepository = tableRepository;
        this.reservationRepository = reservationRepository;
    }


    @Transactional
    @PreAuthorize("hasRole('MANAGER')")
    public TableEntity registerTable(int tableNumber, Integer capacity, TableStatus status, Order currentOrder, Staff currentServer, int xPosition, int yPosition) {
        TableEntity table = new TableEntity(tableNumber, capacity, status, currentOrder, currentServer, xPosition, yPosition);

        return table;
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public Optional<TableEntity> getByTableNumber(int tableNumber) {
        return tableRepository.findByTableNumber(tableNumber);
    }


    public List<TableEntity> getAll() {
        return tableRepository.findAll();
    }


    @Transactional
    @PreAuthorize("hasRole('WORKER')")
    public boolean existsByTableNumber(int tableNumber) {
        return tableRepository.existsByTableNumber(tableNumber);
    }

}
