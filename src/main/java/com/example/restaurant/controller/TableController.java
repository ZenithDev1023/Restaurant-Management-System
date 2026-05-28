package com.example.restaurant.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.restaurant.model.entity.TableEntity;
import com.example.restaurant.service.TableService;

@Controller
@RequestMapping("/api/table")
public class TableController {

    private TableService tableService;

    @Autowired 
    public TableController(TableService tableService) {
        this.tableService = tableService;
    }


    public ResponseEntity<List<TableEntity>> getAllTables() {
        List<TableEntity> tables = tableService.getAll();
        return ResponseEntity.ok(tables);
    }
}
