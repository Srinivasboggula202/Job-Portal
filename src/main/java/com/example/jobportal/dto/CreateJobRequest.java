package com.example.jobportal.dto;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CreateJobRequest {
    private Long companyId;
    private String title;
    private String description;
    private String location;
    private String employmentType;
    private Integer salaryMin;
    private Integer salaryMax;
    private Boolean isRemote;
}
