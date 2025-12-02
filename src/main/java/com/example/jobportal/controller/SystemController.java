package com.example.jobportal.controller;

import com.example.jobportal.service.NotificationService;
import com.example.jobportal.service.AuditLogService;
import com.example.jobportal.entity.Notification;
import com.example.jobportal.entity.AuditLog;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/system")
@RequiredArgsConstructor
public class SystemController {
    private final NotificationService notificationService;
    private final AuditLogService auditLogService;

    @PostMapping("/notify")
    public ResponseEntity<?> notify(@RequestBody Notification n) {
        return ResponseEntity.ok(notificationService.save(n));
    }

    @GetMapping("/notifications/{userId}")
    public ResponseEntity<List<Notification>> notifications(@PathVariable Long userId) {
        return ResponseEntity.ok(notificationService.findByUserId(userId));
    }

    @PostMapping("/audit")
    public ResponseEntity<?> audit(@RequestBody AuditLog log) {
        return ResponseEntity.ok(auditLogService.save(log));
    }

    @GetMapping("/audit/by-actor/{userId}")
    public ResponseEntity<List<AuditLog>> auditByActor(@PathVariable Long userId) {
        return ResponseEntity.ok(auditLogService.findByActorUserId(userId));
    }
}
