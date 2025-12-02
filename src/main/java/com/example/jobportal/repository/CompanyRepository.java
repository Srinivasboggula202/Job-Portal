package com.example.jobportal.repository;

import com.example.jobportal.entity.Company;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
	List<Company> findByStatus(String status);
	List<Company> findByCreatedById(Long userId);
	
	// ✅ NEW:
    Optional<Company> findFirstByCreatedById(Long creatorUserId);
}
