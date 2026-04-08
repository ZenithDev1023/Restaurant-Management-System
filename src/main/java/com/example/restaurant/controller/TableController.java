package com.example.restaurant.controller;

import java.util.List;
import java.util.Optional;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.restaurant.model.entity.Order;
import com.example.restaurant.model.entity.Staff;
import com.example.restaurant.model.entity.Table;
import com.example.restaurant.model.enums.TableStatus;
import com.example.restaurant.service.TableService;

@RestController
@RequestMapping("/api/table")
public class TableController {

    private TableService tableService;

    @Autowired 
    public TableController(TableService tableService) {
        this.tableService = tableService;
    }


    @GetMapping
    public Optional<Table> getTables(
        @RequestParam(required = true) int tableNumber,
        @RequestParam(required = true) Integer capacity,
        @RequestParam(required = true) TableStatus status,
        @RequestParam(required = true) Order currentOrder,
        @RequestParam(required = true) Staff currentServer,
        @RequestParam(required = true) Integer xPosition,
        @RequestParam(required = true) Integer yPosition 
    ) {
        if (tableNumber > 0) {
            return tableService.getByTableNumber(tableNumber);
        } else if (xPosition != null && yPosition != null) {
            return tableService.getByXAndYPosition(xPosition, yPosition);
        } else {
            return tableService.getByOrderAndServer(currentOrder, currentServer);
        } 
    }


    @PutMapping
    public ResponseEntity<Table> updateTable(@RequestBody Table table) {
        Table updatedTable = tableService.updateTable(table);

        if (updatedTable != null) {
            return new ResponseEntity<>(updatedTable, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(updatedTable, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{table_number}")
    public ResponseEntity<String> deleteByTableNumber(@PathVariable int tableNumber) {
        tableService.deleteByTableNumber(tableNumber);
        return new ResponseEntity<>("Table deleted successfully", HttpStatus.OK);
    }

    @DeleteMapping("/{x_position}/{y_position}")
    public ResponseEntity<String> deleteTableByXAndYPosition(@PathVariable int xPosition, @PathVariable int yPosition) {
        tableService.deleteByXAndYPosition(xPosition, yPosition);
        return new ResponseEntity<>("Table deleted successfully", HttpStatus.OK);
    }


    
}
