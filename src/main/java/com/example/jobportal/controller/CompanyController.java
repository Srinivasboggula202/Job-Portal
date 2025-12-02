package com.example.jobportal.controller;

import com.example.jobportal.dto.CompanyRequest;
import com.example.jobportal.entity.Company;
import com.example.jobportal.security.CurrentUserUtil;
import com.example.jobportal.service.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/company")
@RequiredArgsConstructor
public class CompanyController {
    private final CompanyService companyService;
    private final CurrentUserUtil currentUserUtil;

    // create company (userId as query param)
//    @PostMapping
//    public ResponseEntity<?> create(@RequestBody CompanyRequest req, @RequestParam Long userId) {
//        Company c = companyService.createCompany(req, userId);
//        return ResponseEntity.ok(c);
//    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CompanyRequest req) {
        Long creatorUserId = currentUserUtil.getCurrentUserId();
        if (creatorUserId == null) return ResponseEntity.status(401).body("Unauthorized");
        Company c = companyService.createCompany(req, creatorUserId);
        return ResponseEntity.ok(c);
    }
    
    // admin approves
    @PostMapping("/{id}/approve")
    public ResponseEntity<?> approve(@PathVariable Long id, @RequestParam Long adminId) {
        Company c = companyService.approveCompany(id, adminId);
        return ResponseEntity.ok(c);
    }
    
    @GetMapping("/me")
    public ResponseEntity<?> whoami() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return ResponseEntity.status(401).body("No authentication");
        Map<String,Object> m = new HashMap<>();
        m.put("name", auth.getName());            // email
        m.put("auth", auth.isAuthenticated());
        m.put("authorities", auth.getAuthorities()); // roles present here
        return ResponseEntity.ok(m);
    }
    
    // ✅ NEW: get the company created by the current logged-in user (recruiter)
    @GetMapping("/my")
    public ResponseEntity<?> getMyCompany() {
        Long userId = currentUserUtil.getCurrentUserId();
        if (userId == null) return ResponseEntity.status(401).body("Unauthorized");

        Company c = companyService.findByCreatorUserId(userId)
                .orElseThrow(() -> new RuntimeException("Company not found"));

        return ResponseEntity.ok(c);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Company>> listByStatus(@PathVariable String status) {
        return ResponseEntity.ok(companyService.listByStatus(status));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return ResponseEntity.ok(companyService.getById(id));
    }
}
