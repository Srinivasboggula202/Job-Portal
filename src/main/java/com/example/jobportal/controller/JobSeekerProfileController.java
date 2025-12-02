//package com.example.jobportal.controller;
//
//import com.example.jobportal.entity.JobSeekerProfile;
//import com.example.jobportal.service.JobSeekerProfileService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/seeker-profile")
//@RequiredArgsConstructor
//public class JobSeekerProfileController {
//    private final JobSeekerProfileService service;
//
//    @PostMapping
//    public ResponseEntity<?> save(@RequestBody JobSeekerProfile profile) {
//        JobSeekerProfile p = service.createOrUpdate(profile);
//        return ResponseEntity.ok(p);
//    }
//
//    @GetMapping("/by-user/{userId}")
//    public ResponseEntity<?> getByUser(@PathVariable Long userId) {
//        return ResponseEntity.of(service.findByUserId(userId));
//    }
//}

package com.example.jobportal.controller;

import com.example.jobportal.entity.JobSeekerProfile;
import com.example.jobportal.security.CurrentUserUtil;
import com.example.jobportal.service.FileStorageService;
import com.example.jobportal.service.JobSeekerProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.util.Map;

@RestController
@RequestMapping("/api/seeker-profile")
@RequiredArgsConstructor
public class JobSeekerProfileController {

    private final JobSeekerProfileService profileService;
    private final FileStorageService fileStorageService;
    private final CurrentUserUtil currentUserUtil;

    // Existing endpoint (create or update full profile)
    @PostMapping
    public ResponseEntity<?> save(@RequestBody JobSeekerProfile profile) {
        JobSeekerProfile p = profileService.createOrUpdate(profile);
        return ResponseEntity.ok(p);
    }

    // New multipart endpoint: upload resume AND store its path in user's JobSeekerProfile
    @PostMapping("/upload-resume")
    public ResponseEntity<?> uploadResume(@RequestParam("file") MultipartFile file) {
        Long userId = currentUserUtil.getCurrentUserId();
        if (userId == null) return ResponseEntity.status(401).body("Unauthorized");

        // Save file to disk (FileStorageService handles filename generation/sanitization)
        Path stored = fileStorageService.saveResume(file, userId);
        String filename = stored.getFileName().toString();
        // Build the public relative path (matches WebMvcConfig mapping)
        String relativePath = "/uploads/resumes/" + filename;

        // Update or create the seeker's profile with resumePath
        JobSeekerProfile updated = profileService.updateResumePath(userId, relativePath);

        return ResponseEntity.ok(Map.of(
                "fileName", filename,
                "path", relativePath,
                "profile", updated
        ));
    }
    
    @PutMapping
    public ResponseEntity<?> updateProfile(@RequestBody JobSeekerProfile updatedProfile) {

        Long userId = currentUserUtil.getCurrentUserId();

        if (userId == null) {
            return ResponseEntity.status(401).body("Unauthorized");
        }

        JobSeekerProfile saved = profileService.updateProfile(userId, updatedProfile);

        return ResponseEntity.ok(saved);
    }
}

