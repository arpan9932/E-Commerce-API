package com.example.ecommerce.controller;

import com.example.ecommerce.model.Role;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
// Quick bootstrap endpoint to create an admin user (remove/secure in production)
    @PostMapping("/bootstrap-admin")
    public ResponseEntity<?> bootstrap(@RequestParam String email, @RequestParam
    String password) {
        if (userRepository.existsByEmail(email)) return
                ResponseEntity.badRequest().body("Exists");
        User u =
                User.builder().email(email).password(encoder.encode(password)).role(Role.ADMIN).build();
        userRepository.save(u);
        return ResponseEntity.ok("Admin created");
    }
}

