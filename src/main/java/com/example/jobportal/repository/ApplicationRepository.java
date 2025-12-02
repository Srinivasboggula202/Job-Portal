package com.example.jobportal.repository;
import com.example.jobportal.entity.Application;
import com.example.jobportal.entity.Job;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
public interface ApplicationRepository extends JpaRepository<Application, Long> {
	
	List<Application> findByJobId(Long jobId);
	List<Application> findByApplicantId(Long applicantId);
	Optional<Application> findByJobIdAndApplicantId(Long jobId, Long applicantid);
	List<Application> findByJob(Job job);
}

