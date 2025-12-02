package com.example.jobportal.service;

import java.nio.file.Path;

import org.springframework.web.multipart.MultipartFile;

//import jakarta.persistence.criteria.Path;

public interface FileStorageService {
	Path saveResume(MultipartFile file, Long userId);
	Path loadResumePath(String storedFileName);
}
