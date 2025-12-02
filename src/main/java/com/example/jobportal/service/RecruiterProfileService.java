package com.example.jobportal.service;
import com.example.jobportal.entity.RecruiterProfile;
import java.util.List;
import java.util.Optional;

public interface RecruiterProfileService {
    RecruiterProfile createOrUpdateProfile(RecruiterProfile profile);
    Optional<RecruiterProfile> findByUserId(Long userId);
    List<RecruiterProfile> findByCompanyId(Long companyId);
}
