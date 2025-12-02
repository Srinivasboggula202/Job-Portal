package com.example.jobportal.service;
import com.example.jobportal.entity.Job;
import com.example.jobportal.dto.CreateJobRequest;
import java.util.List;

public interface JobService {
    Job createJob(CreateJobRequest req, Long postedByUserId);
    List<Job> findActiveJobs();
    Job getById(Long id);
	List<Job> findByCompanyId(Long companyId);
	List<Job> findAllApproved();
}

