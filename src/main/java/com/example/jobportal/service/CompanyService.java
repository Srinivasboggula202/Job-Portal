package com.example.jobportal.service;
import com.example.jobportal.entity.Company;
import com.example.jobportal.dto.CompanyRequest;
import java.util.List;
import java.util.Optional;

public interface CompanyService {
    Company createCompany(CompanyRequest req, Long creatorUserId);
    Company approveCompany(Long companyId, Long adminUserId);
    List<Company> listByStatus(String status);
    Company getById(Long id);
    
 // ✅ NEW:
    Optional<Company> findByCreatorUserId(Long creatorUserId);
}
