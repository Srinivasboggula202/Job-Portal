package com.example.jobportal.service;
import com.example.jobportal.entity.Application;

import java.util.List;

import com.example.jobportal.dto.ApplyJobRequest;

public interface ApplicationService {
    Application applyToJob(ApplyJobRequest req, Long applicantUserId);

	List<Application> findByJobId(Long jobId);
}
