package com.example.jobportal.service;

import com.example.jobportal.dto.RegisterRequest;
import com.example.jobportal.dto.AuthResponse;
import com.example.jobportal.entity.User;

public interface AuthService {
    User register(RegisterRequest req);
    AuthResponse loginAndGetToken(String email, String password);
}
