package com.example.anotheruserapi.controller;

import com.example.anotheruserapi.auth.RegisterRequest;
import com.example.anotheruserapi.domain.User;
import com.example.anotheruserapi.dto.LoginRequest;
import com.example.anotheruserapi.dto.LoginResponse;
import com.example.anotheruserapi.repository.UserRepository;
import com.example.anotheruserapi.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            return ResponseEntity.badRequest().body("User already exists");
        }

        User user = new User();
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));

        userRepository.save(user);

        return ResponseEntity.ok("User registered");
    }
}
