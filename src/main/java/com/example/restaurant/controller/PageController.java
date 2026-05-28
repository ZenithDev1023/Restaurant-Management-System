package com.example.restaurant.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import com.example.restaurant.dto.request.SignupRequestDTO;

@Controller
public class PageController {

    @GetMapping("/")
    public String showMainPage() {
        return "main";
    }

    @GetMapping("/profile")
    public String showProfilePage() {
        return "profile";
    }
}
