package com.example.restaurant.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

import com.example.restaurant.service.AuthService;

import com.example.restaurant.dto.request.VerifyRequestDTO;
import com.example.restaurant.dto.request.SignupRequestDTO;


@Controller
@RequestMapping("/auth")
public class AuthController {

    private AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }


    @GetMapping("/verify")
    public String showVerifyPage(
        @RequestParam(required = false) String email,
        Model model
    ) {
       model.addAttribute("email", email);
       model.addAttribute("verifyRequest", new VerifyRequestDTO());

       return "verify";
    }


    @GetMapping("/signup")
    public String showSignupPage(Model model) {
        model.addAttribute("signup request", new SignupRequestDTO());
        return "signup";
    }

    @GetMapping("/login")
    public String showLoginPage(
        @RequestParam(required = false) String error,
        @RequestParam(required = false) String registered,
        Model model
    ) {
        if (error != null) {
            model.addAttribute("error", "Invalid username or password");
        }

        if (registered != null) {
            model.addAttribute("registered", "Successfully registered");
        }

        return "login";
    }
    

    @PostMapping("/signup")
    public String signUp(
        @Valid SignupRequestDTO signupRequest, 
        BindingResult result, 
        RedirectAttributes redirectAttributes
    ) {
        if (result.hasErrors()) {
            return "redirect:/auth/signup";
        }

        try {
            authService.signup(signupRequest);
            redirectAttributes.addAttribute("email", signupRequest.getEmail());
            return "redirect:/auth/verify";

        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/auth/signup";
        }

    }


    @PostMapping("/verify")
    public String verifyUser(
        @Valid VerifyRequestDTO verifyRequest,
        BindingResult result,
        RedirectAttributes redirectAttributes
    ) {

        if (result.hasErrors()) {
            return "redirect:/auth/verify";
        }

        try {
            authService.verifyUser(verifyRequest);
            redirectAttributes.addAttribute("message", "Account verified successfully");
            return "redirect:/auth/login";

        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/auth/verify?email=" + verifyRequest.getEmail();
        }
    }



    @PostMapping("/resend")
    public String resendVerificationCode(
        @RequestParam String email, 
        RedirectAttributes redirectAttributes
    ) {
        try {
            authService.resendVerificationCode(email);
            redirectAttributes.addFlashAttribute("message", "Verification code resent");
            return "redirect:/auth/verify";

        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/auth/signup";
        }
    }
}
