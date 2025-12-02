package com.example.jobportal.service.impl;

import com.example.jobportal.entity.Notification;
import com.example.jobportal.repository.NotificationRepository;
import com.example.jobportal.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {
    private final NotificationRepository repo;

    @Override
    public Notification save(Notification notification) {
        return repo.save(notification);
    }

    @Override
    public List<Notification> findByUserId(Long userId) {
        return repo.findByUserIdOrderByCreatedAtDesc(userId);
    }

    @Override
    public long unreadCount(Long userId) {
        return repo.countByUserIdAndIsReadFalse(userId);
    }
}
