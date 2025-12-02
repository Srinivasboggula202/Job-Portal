package com.example.jobportal.service.impl;

import com.example.jobportal.entity.RecruiterProfile;
import com.example.jobportal.repository.RecruiterProfileRepository;
import com.example.jobportal.repository.CompanyRepository;
import com.example.jobportal.repository.UserRepository;
import com.example.jobportal.service.RecruiterProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RecruiterProfileServiceImpl implements RecruiterProfileService {
    private final RecruiterProfileRepository repo;
    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;

    @Override
    public RecruiterProfile createOrUpdateProfile(RecruiterProfile profile) {
        // ensure user exists
        userRepository.findById(profile.getUser().getId()).orElseThrow();
        if (profile.getCompany() != null && profile.getCompany().getId() != null) {
            companyRepository.findById(profile.getCompany().getId()).orElseThrow();
        }
        return repo.save(profile);
    }

    @Override
    public Optional<RecruiterProfile> findByUserId(Long userId) {
        return repo.findByUserId(userId);
    }

    @Override
    public List<RecruiterProfile> findByCompanyId(Long companyId) {
        return repo.findByCompanyId(companyId);
    }
}
