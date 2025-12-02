package com.example.jobportal.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "applications", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"job_id", "applicant_id"})
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false)
    @JoinColumn(name="job_id")
    private Job job;

    @ManyToOne(optional=false)
    @JoinColumn(name="applicant_id")
    private User applicant;

    private String resumeSnapshotPath;

    @Column(columnDefinition="TEXT")
    private String coverLetter;

    private String status = "APPLIED";

    private Instant appliedAt;
    private Instant updatedAt;

    @PrePersist
    public void prePersist() {
        appliedAt = Instant.now();
        updatedAt = Instant.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = Instant.now();
    }
}
