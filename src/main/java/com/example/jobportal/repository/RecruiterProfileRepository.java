package com.example.jobportal.repository;

import com.example.jobportal.entity.RecruiterProfile;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RecruiterProfileRepository extends JpaRepository<RecruiterProfile, Long> {
    Optional<RecruiterProfile> findByUserId(Long userId);
    List<RecruiterProfile> findByCompanyId(Long companyId);
}

