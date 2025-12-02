package com.example.jobportal.service;
import com.example.jobportal.entity.AuditLog;
import java.util.List;

public interface AuditLogService {
    AuditLog save(AuditLog log);
    List<AuditLog> findByActorUserId(Long userId);
}

