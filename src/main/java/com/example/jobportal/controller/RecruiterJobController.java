package com.example.jobportal.controller;

import com.example.jobportal.entity.Application;
import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.RecruiterProfile;
import com.example.jobportal.entity.Company;
import com.example.jobportal.service.JobService;
import com.example.jobportal.service.ApplicationService;
import com.example.jobportal.service.RecruiterProfileService;
import com.example.jobportal.security.CurrentUserUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/recruiter")
@RequiredArgsConstructor
public class RecruiterJobController {

    private final JobService jobService;
    private final ApplicationService applicationService;
    private final RecruiterProfileService recruiterProfileService;
    private final CurrentUserUtil currentUserUtil;

    /**
     * List jobs posted by the recruiter's company.
     * Works for recruiters who have recruiter_profile.company set.
     */
    @GetMapping("/jobs")
    public ResponseEntity<?> listMyCompanyJobs() {
        Long userId = currentUserUtil.getCurrentUserId();
        if (userId == null) return ResponseEntity.status(401).body("Unauthorized");

        // get recruiter profile
        RecruiterProfile rp = recruiterProfileService.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Recruiter profile not found"));

        Company company = rp.getCompany();
        if (company == null) return ResponseEntity.badRequest().body("Recruiter not linked to a company");

        List<Job> jobs = jobService.findByCompanyId(company.getId());
        return ResponseEntity.ok(jobs);
    }

    /**
     * List applications for a specific job.
     * Only allowed if the job belongs to the recruiter's company.
     */
    @GetMapping("/jobs/{jobId}/applications")
    public ResponseEntity<?> listApplicants(@PathVariable Long jobId) {
        Long userId = currentUserUtil.getCurrentUserId();
        if (userId == null) return ResponseEntity.status(401).body("Unauthorized");

        RecruiterProfile rp = recruiterProfileService.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Recruiter profile not found"));
        Company company = rp.getCompany();
        if (company == null) return ResponseEntity.badRequest().body("Recruiter not linked to a company");

        // verify job belongs to company
        Job job = jobService.getById(jobId);
        if (!job.getCompany().getId().equals(company.getId())) {
            return ResponseEntity.status(403).body("You are not allowed to view applicants for this job");
        }

        List<Application> apps = applicationService.findByJobId(jobId);
        return ResponseEntity.ok(apps);
    }
}
