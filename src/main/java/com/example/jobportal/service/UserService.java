package com.example.jobportal.service;

import com.example.jobportal.dto.UpdateUserRequest;
import com.example.jobportal.entity.User;

import java.util.Optional;

public interface UserService {

    User updateUser(Long userId, UpdateUserRequest req);

    Optional<User> getUserById(Long id);

    Optional<User> getUserByEmail(String email);
}
