package com.example.jobportal.controller;

import com.example.jobportal.dto.CreateJobRequest;
import com.example.jobportal.entity.Job;
import com.example.jobportal.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {
    private final JobService jobService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateJobRequest req, @RequestParam Long userId) {
        Job j = jobService.createJob(req, userId);
        return ResponseEntity.ok(j);
    }
    
    @GetMapping
    public List<Job> listAll() {
        return jobService.findAllApproved(); // or findAll()
    }

    @GetMapping("/active")
    public ResponseEntity<List<Job>> active() {
        return ResponseEntity.ok(jobService.findActiveJobs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return ResponseEntity.ok(jobService.getById(id));
    }
}
