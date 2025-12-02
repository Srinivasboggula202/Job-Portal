package com.example.jobportal.service.impl;

import com.example.jobportal.dto.CreateJobRequest;
import com.example.jobportal.entity.Company;
import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.User;
import com.example.jobportal.repository.CompanyRepository;
import com.example.jobportal.repository.JobRepository;
import com.example.jobportal.repository.UserRepository;
import com.example.jobportal.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {
    private final JobRepository jobRepo;
    private final CompanyRepository companyRepo;
    private final UserRepository userRepo;

    @Override
    public Job createJob(CreateJobRequest req, Long postedByUserId) {
        Company c = companyRepo.findById(req.getCompanyId()).orElseThrow(() -> new RuntimeException("Company not found"));
        if (!"APPROVED".equalsIgnoreCase(c.getStatus())) throw new RuntimeException("Company not approved");
        User poster = userRepo.findById(postedByUserId).orElseThrow();
        Job job = Job.builder()
                .company(c)
                .title(req.getTitle())
                .description(req.getDescription())
                .location(req.getLocation())
                .employmentType(req.getEmploymentType())
                .salaryMin(req.getSalaryMin())
                .salaryMax(req.getSalaryMax())
                .isRemote(req.getIsRemote() != null ? req.getIsRemote() : false)
                .postedBy(poster)
                .isActive(true)
                .build();
        return jobRepo.save(job);
    }

    @Override
    public List<Job> findActiveJobs() {
        return jobRepo.findByIsActiveTrue();
    }

    @Override
    public Job getById(Long id) {
        return jobRepo.findById(id).orElseThrow(() -> new RuntimeException("Job not found"));
    }
    
    @Override
    public List<Job> findByCompanyId(Long companyId) {
        return jobRepo.findByCompanyId(companyId);
    }

	@Override
	public List<Job> findAllApproved() {
		// TODO Auto-generated method stub
		return null;
	}

}
