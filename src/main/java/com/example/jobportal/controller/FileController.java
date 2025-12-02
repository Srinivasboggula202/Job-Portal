package com.example.jobportal.controller;

import com.example.jobportal.security.CurrentUserUtil;
import com.example.jobportal.service.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.util.Map;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class FileController {

    private final FileStorageService fileStorageService;
    private final CurrentUserUtil currentUserUtil;

    // Upload resume and return stored filename or URL
    @PostMapping("/upload-resume")
    public ResponseEntity<?> uploadResume(@RequestParam("file") MultipartFile file) {
        Long userId = currentUserUtil.getCurrentUserId(); // get from token
        if (userId == null) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
        Path stored = fileStorageService.saveResume(file, userId);
        // store only relative filename or path in DB (not absolute)
        String filename = stored.getFileName().toString();
        String relativePath = "/uploads/" + "resumes/" + filename; // use consistent mapping below
        return ResponseEntity.ok().body(Map.of("fileName", filename, "path", relativePath));
    }

    // Download resume by stored file name (optional)
    @GetMapping("/download/resumes/{fileName:.+}")
    public ResponseEntity<Resource> downloadResume(@PathVariable String fileName) {
        Path p = fileStorageService.loadResumePath(fileName);
        Resource resource = new FileSystemResource(p.toFile());
        if (!resource.exists()) return ResponseEntity.notFound().build();
        String contentType = "application/octet-stream";
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(contentType))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                .body(resource);
    }
}
