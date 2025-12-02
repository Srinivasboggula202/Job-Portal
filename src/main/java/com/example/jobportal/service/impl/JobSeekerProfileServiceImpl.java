package com.example.jobportal.service.impl;

import com.example.jobportal.entity.JobSeekerProfile;
import com.example.jobportal.entity.User;
import com.example.jobportal.repository.JobSeekerProfileRepository;
import com.example.jobportal.repository.UserRepository;
import com.example.jobportal.service.JobSeekerProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class JobSeekerProfileServiceImpl implements JobSeekerProfileService {
    private final JobSeekerProfileRepository repo;
    private final UserRepository userRepository;

    @Override
    public JobSeekerProfile createOrUpdate(JobSeekerProfile profile) {
        userRepository.findById(profile.getUser().getId()).orElseThrow();
        return repo.save(profile);
    }

    @Override
    public Optional<JobSeekerProfile> findByUserId(Long userId) {
        return repo.findByUserId(userId);
    }
    
    @Override
    public JobSeekerProfile updateResumePath(Long userId, String resumePath) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Optional<JobSeekerProfile> existing = repo.findByUserId(userId);

        JobSeekerProfile profile;
        if (existing.isPresent()) {
            profile = existing.get();
            profile.setResumePath(resumePath);
        } else {
            profile = JobSeekerProfile.builder()
                    .user(user)
                    .resumePath(resumePath)
                    .createdAt(Instant.now())
                    .build();
        }
        return repo.save(profile);
    }

	@Override
	public JobSeekerProfile updateProfile(Long userId, JobSeekerProfile updatedProfile) {
		// TODO Auto-generated method stub
		JobSeekerProfile profile = repo.findByUserId(userId)
	            .orElseThrow(() -> new RuntimeException("Job seeker profile not found"));

	    // ✅ Update only provided fields

	    if (updatedProfile.getSkills() != null)
	        profile.setSkills(updatedProfile.getSkills());

	    if (updatedProfile.getExperienceYears() != null)
	        profile.setExperienceYears(updatedProfile.getExperienceYears());

	    if (updatedProfile.getLocation() != null)
	        profile.setLocation(updatedProfile.getLocation());

	    if (updatedProfile.getBio() != null)
	        profile.setBio(updatedProfile.getBio());

	    if (updatedProfile.getResumePath() != null)
	        profile.setResumePath(updatedProfile.getResumePath());

	    return repo.save(profile);
	}
}
