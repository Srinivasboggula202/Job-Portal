package com.example.jobportal.service.impl;

import com.example.jobportal.entity.AuditLog;
import com.example.jobportal.repository.AuditLogRepository;
import com.example.jobportal.service.AuditLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditLogServiceImpl implements AuditLogService {
    private final AuditLogRepository repo;

    @Override
    public AuditLog save(AuditLog log) {
        return repo.save(log);
    }

    @Override
    public List<AuditLog> findByActorUserId(Long userId) {
        return repo.findByActorUserId(userId);
    }
}

