package com.example.jobportal.security;

import com.example.jobportal.entity.User;
import com.example.jobportal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CurrentUserUtil {
    private final UserRepository userRepository;

    /**
     * Returns currently authenticated user email (subject) or null
     */
    public String getCurrentEmail() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return null;
        return auth.getName(); // we're using email as username in CustomUserDetailsService
    }

    /**
     * Returns current User entity (if present)
     */
    public Optional<User> getCurrentUser() {
        String email = getCurrentEmail();
        if (email == null) return Optional.empty();
        return userRepository.findByEmail(email);
    }

    public Long getCurrentUserId() {
        return getCurrentUser().map(User::getId).orElse(null);
    }
}
