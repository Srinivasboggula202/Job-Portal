package com.example.jobportal.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.jobportal.dto.ApplyJobRequest;
import com.example.jobportal.entity.Application;
import com.example.jobportal.security.CurrentUserUtil;
import com.example.jobportal.service.ApplicationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {
	private final CurrentUserUtil currentUserUtil;
    private final ApplicationService service;

    @PostMapping("/apply")
    public ResponseEntity<?> apply(@RequestBody ApplyJobRequest req, @RequestParam Long userId) {
        Application a = service.applyToJob(req, userId);
        return ResponseEntity.ok(a);
    }
    
    @GetMapping("/my")
    public List<Application> myApplications() {
        Long userId = currentUserUtil.getCurrentUserId();
        return service.findByJobId(userId);
    }
}
