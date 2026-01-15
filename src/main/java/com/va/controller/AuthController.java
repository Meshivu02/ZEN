package com.va.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.va.model.User;
import com.va.service.UserService;

import java.time.LocalDateTime;

@Controller
public class AuthController {

    private final UserService service;

    // ✅ Constructor Injection (BEST PRACTICE)
    public AuthController(UserService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    // -------- REGISTER --------
    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerSubmit(@ModelAttribute User user) {
        service.save(user);
        return "redirect:/login";
    }

    // -------- LOGIN --------
    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String loginSubmit(
            @RequestParam String email,
            @RequestParam String password,
            Model model) {

        // ✅ Correct usage
        User user = service.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {

            // 🔹 UPDATE LOGIN TIME
            user.setLastLogin(LocalDateTime.now());
            service.save(user);

            model.addAttribute("username", user.getUsername());
            model.addAttribute("loginTime", user.getLastLogin());

            return "home";
        }

        model.addAttribute("error", "Invalid email or password");
        return "login";
    }
}
