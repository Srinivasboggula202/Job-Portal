package com.example.jobportal.dto;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CompanyRequest {
    private String name;
    private String website;
    private String address;
}
