package com.example.jobportal.controller;

import com.example.jobportal.dto.AuthRequest;
import com.example.jobportal.dto.RegisterRequest;
import com.example.jobportal.dto.AuthResponse;
import com.example.jobportal.entity.User;
import com.example.jobportal.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        User u = authService.register(req);
        u.setPassword(null);
        return ResponseEntity.ok(u);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        AuthResponse resp = authService.loginAndGetToken(req.getEmail(), req.getPassword());
        return ResponseEntity.ok(resp);
    }
}
