package com.example.restaurant.controller;

import com.example.restaurant.model.entity.Staff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

import com.example.restaurant.service.StaffService;

@Controller
@RequestMapping("/staff")
public class StaffController {

    private StaffService staffService;

    @Autowired
    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }


    @PreAuthorize("hasAnyRole('Admin', 'Pm', 'Dev')")
    public ResponseEntity<List<Staff>> getStaff() {
        List<Staff> staff = staffService.getAll();
        return ResponseEntity.ok(staff);
    }
}
