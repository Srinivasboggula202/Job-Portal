package com.example.jobportal.service;
import com.example.jobportal.entity.JobSeekerProfile;
import java.util.Optional;

public interface JobSeekerProfileService {
    JobSeekerProfile createOrUpdate(JobSeekerProfile profile);
    Optional<JobSeekerProfile> findByUserId(Long userId);
    
    JobSeekerProfile updateResumePath(Long userId, String resumePath);
	JobSeekerProfile updateProfile(Long userId, JobSeekerProfile updatedProfile);
}
