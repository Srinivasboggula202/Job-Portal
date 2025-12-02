package com.example.jobportal.service.impl;

import com.example.jobportal.dto.CompanyRequest;
import com.example.jobportal.entity.Company;
import com.example.jobportal.entity.User;
import com.example.jobportal.repository.CompanyRepository;
import com.example.jobportal.repository.UserRepository;
import com.example.jobportal.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {
    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;

    @Override
    public Company createCompany(CompanyRequest req, Long creatorUserId) {
        User creator = userRepository.findById(creatorUserId).orElseThrow(() -> new RuntimeException("Creator not found"));
        Company c = Company.builder()
                .name(req.getName())
                .website(req.getWebsite())
                .address(req.getAddress())
                .status("PENDING")
                .createdBy(creator)
                .build();
        return companyRepository.save(c);
    }

    @Override
    public Company approveCompany(Long companyId, Long adminUserId) {
        Company c = companyRepository.findById(companyId).orElseThrow(() -> new RuntimeException("Company not found"));
        User admin = userRepository.findById(adminUserId).orElseThrow(() -> new RuntimeException("Admin not found"));
        c.setStatus("APPROVED");
        c.setVerifiedBy(admin);
        c.setVerifiedAt(Instant.now());
        return companyRepository.save(c);
    }

    @Override
    public List<Company> listByStatus(String status) {
        return companyRepository.findByStatus(status);
    }

    @Override
    public Company getById(Long id) {
        return companyRepository.findById(id).orElseThrow(() -> new RuntimeException("Company not found"));
    }

	@Override
	public Optional<Company> findByCreatorUserId(Long creatorUserId) {
		// TODO Auto-generated method stub
		return companyRepository.findFirstByCreatedById(creatorUserId);
	}
}
