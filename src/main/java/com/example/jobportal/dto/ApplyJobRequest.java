package com.example.jobportal.dto;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ApplyJobRequest {
    private Long jobId;
    private String coverLetter;
    private String resumePath; // optional
}
