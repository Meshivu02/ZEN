package com.va.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.va.repository.UserRepository;

@RestController
public class ValidationController {

    private final UserRepository userRepository;

    public ValidationController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ✅ CHECK USERNAME
    @GetMapping("/api/check-username")
    public boolean checkUsername(@RequestParam String username) {
        return userRepository.findByUsername(username) != null;
    }

    // ✅ CHECK EMAIL
    @GetMapping("/api/check-email")
    public boolean checkEmail(@RequestParam String email) {
        return userRepository.findByEmail(email) != null;
    }
}
