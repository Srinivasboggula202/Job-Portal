package com.example.jobportal.controller;

import com.example.jobportal.entity.RecruiterProfile;
import com.example.jobportal.service.RecruiterProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recruiter-profile")
@RequiredArgsConstructor
public class RecruiterProfileController {
    private final RecruiterProfileService service;

    @PostMapping
    public ResponseEntity<?> save(@RequestBody RecruiterProfile profile) {
        RecruiterProfile p = service.createOrUpdateProfile(profile);
        return ResponseEntity.ok(p);
    }

    @GetMapping("/by-user/{userId}")
    public ResponseEntity<?> getByUser(@PathVariable Long userId) {
        return ResponseEntity.of(service.findByUserId(userId));
    }

    @GetMapping("/by-company/{companyId}")
    public ResponseEntity<List<RecruiterProfile>> getByCompany(@PathVariable Long companyId) {
        return ResponseEntity.ok(service.findByCompanyId(companyId));
    }
}
