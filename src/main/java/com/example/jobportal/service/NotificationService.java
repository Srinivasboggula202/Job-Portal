package com.example.jobportal.service;
import com.example.jobportal.entity.Notification;
import java.util.List;

public interface NotificationService {
    Notification save(Notification notification);
    List<Notification> findByUserId(Long userId);
    long unreadCount(Long userId);
}
