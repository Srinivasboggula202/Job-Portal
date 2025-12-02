package com.example.jobportal.repository;
import com.example.jobportal.entity.Job;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
public interface JobRepository extends JpaRepository<Job, Long> {
	List<Job> findByCompanyId(Long companyId);
	List<Job> findByIsActiveTrue();
	List<Job> findByTitleContainingIgnoreCase(String title);
	List<Job> findByLocationContainingIgnoreCase(String location);
}