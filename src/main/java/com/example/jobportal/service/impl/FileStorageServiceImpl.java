package com.example.jobportal.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.example.jobportal.service.FileStorageService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class FileStorageServiceImpl implements FileStorageService {
	
	@Value("${app.upload.dir}")
	private String uploadDirRoot;
	
	@Value("${app.upload.resumes.subdir}")
	private String resumesSubdir;
	
	private Path getResumeDir() {
		Path p = Paths.get(uploadDirRoot).resolve(resumesSubdir).toAbsolutePath().normalize();
		try {
			Files.createDirectories(p);
		}catch(IOException e) {
			throw new RuntimeException("Could not create upload directory", e);
		}
		return p;
	}
	
	@Override
	public Path saveResume(MultipartFile file, Long userId) {
		if (file == null || file.isEmpty()) throw new RuntimeException("Empty file");
		String original = StringUtils.cleanPath(file.getOriginalFilename());
		original = original.replace(". . "," _ ");
		String ext= "";
		int i = original.lastIndexOf('.');
		if(i > 0) ext = original.substring(i);
		String storedFileName = String.format("%d_%d_%s%s", userId == null ? 0L : userId, Instant.now().toEpochMilli(), UUID.randomUUID().toString(), ext);
		Path target = getResumeDir().resolve(storedFileName);
		try {
			Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
		} catch(IOException e) {
			throw new RuntimeException("Failed to store file", e);
		}
		return target;
	}
	
	@Override
	public Path loadResumePath(String storedFileName) {
		Path p = Paths.get(uploadDirRoot).resolve(resumesSubdir).resolve(storedFileName).toAbsolutePath().normalize();
		if (!Files.exists(p)) throw new RuntimeException("File not found");
		return p;
	}

}
