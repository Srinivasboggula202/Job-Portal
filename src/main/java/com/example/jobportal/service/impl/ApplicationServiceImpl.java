package com.example.jobportal.service.impl;

import com.example.jobportal.dto.ApplyJobRequest;
import com.example.jobportal.entity.Application;
import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.User;
import com.example.jobportal.repository.ApplicationRepository;
import com.example.jobportal.repository.JobRepository;
import com.example.jobportal.repository.UserRepository;
import com.example.jobportal.service.ApplicationService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {
    private final ApplicationRepository appRepo;
    private final JobRepository jobRepo;
    private final UserRepository userRepo;

    @Override
    @Transactional
    public Application applyToJob(ApplyJobRequest req, Long applicantUserId) {
        Job job = jobRepo.findById(req.getJobId()).orElseThrow(() -> new RuntimeException("Job not found"));
        User applicant = userRepo.findById(applicantUserId).orElseThrow(() -> new RuntimeException("Applicant not found"));

        if (appRepo.findByJobIdAndApplicantId(job.getId(), applicant.getId()).isPresent()) {
            throw new RuntimeException("Already applied for this job");
        }

        Application app = Application.builder()
                .job(job)
                .applicant(applicant)
                .resumeSnapshotPath(req.getResumePath())
                .coverLetter(req.getCoverLetter())
                .status("APPLIED")
                .build();

        return appRepo.save(app);
    }

	@Override
	public List<Application> findByJobId(Long jobId) {
		// TODO Auto-generated method stub
		Job job = jobRepo.findById(jobId).orElseThrow();
	    return appRepo.findByJob(job);
	}
}
