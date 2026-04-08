package com.example.restaurant.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.restaurant.model.entity.Order;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.entity.Table;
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
    public Table registerTable(int tableNumber, Integer capacity, TableStatus status, Order currentOrder, Staff currentServer, int xPosition, int yPosition) {
        Table table = new Table(tableNumber, capacity, status, currentOrder, currentServer, xPosition, yPosition);

        return table;
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public Optional<Table> getByTableNumber(int tableNumber) {
        return tableRepository.findByTableNumber(tableNumber);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public Optional<Table> getByXAndYPosition(int xPosition, int yPosition) {
        return tableRepository.findByXAndYPosition(xPosition, yPosition);
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('MANAGER')")
    public Optional<Table> getByOrderAndServer(Order currentOrder, Staff currentServer) {
        return tableRepository.findByOrderAndServer(currentOrder, currentServer);
    }


    @Transactional(readOnly = true)
    @PreAuthorize("hasRole{'WORKER')")
    public Table findBestAvailableTable(int partySize, LocalDateTime now) {
        List<Table> availableTables = tableRepository.findByStatus(TableStatus.AVAILABLE);

        return availableTables.stream()
            .filter(t -> t.getCapacity() >= partySize)
            .filter(t -> !reservationRepository.existsByTime(t, now, now.plusMinutes(60)
        ))
        .findFirst()
        .orElseThrow(() -> new RuntimeException("No suitable table found"));
    }


    @Transactional(readOnly = true)
    @PreAuthorize("hasRole('WORKER')")
    public Table getUpcomingReservations(int tableNumber) {
        Table table = tableRepository.findByTableNumber(tableNumber)
            .orElseThrow(() -> new RuntimeException("Table not found"));

        return reservationRepository.findByTableAndDatetime(table, LocalDateTime.now());
    }


    @Transactional
    @PreAuthorize("hasRole('WORKER')")
    public boolean existsByTableNumber(int tableNumber) {
        return tableRepository.existsByTableNumber(tableNumber);
    }

    @Transactional
    @PreAuthorize("hasRole('WORKER')")
    public boolean existsByXAndYPosition(int xPosition, int yPosition) {
        return tableRepository.existsByXAndYPosition(xPosition, yPosition);
    }


    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public Table updateTable(Table updatedTable) {
        Table table = tableRepository
            .findByTableNumber(updatedTable.getTableNumber())
            .orElseThrow(() -> new RuntimeException("Table not found"));

            table.setTableNumber(updatedTable.getTableNumber());
            table.setCapacity(updatedTable.getCapacity());
            table.setStatus(updatedTable.getStatus());
            table.setCurrentOrder(updatedTable.getCurrentOrder());
            table.setCurrentServer(updatedTable.getCurrentServer());
            table.setXPosition(updatedTable.getXPosition());
            table.setYPosition(updatedTable.getYPosition());

            return table;
    }

    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByTableNumber(int tableNumber) {

        boolean hasReservations = reservationRepository.existsByTableNumber(tableNumber, LocalDateTime.now());
        if (hasReservations) {
            throw new RuntimeException("Cannot delete a table with future reservations");
        }

        tableRepository.deleteByTableNumber(tableNumber);
    }
    
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteByXAndYPosition(int xPosition, int yPosition) {
        tableRepository.deleteByXAndYPosition(xPosition, yPosition);
    }
}
