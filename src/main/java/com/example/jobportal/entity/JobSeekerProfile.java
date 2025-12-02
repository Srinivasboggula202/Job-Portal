package com.example.jobportal.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "job_seeker_profiles")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class JobSeekerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 1:1 mapping: one User -> one JobSeekerProfile
     * user_id is unique in DB
     */
    @OneToOne(optional = false)
    @JoinColumn(name = "user_id", unique = true, nullable = false)
    private User user;

    /**
     * Path or URL to the current resume (file storage handled separately)
     */
    @Column(name = "resume_path", length = 1024)
    private String resumePath;

    /**
     * skills stored as JSON array (e.g. '["Java","Spring","SQL"]')
     * If your DB doesn't support JSON, change columnDefinition to TEXT.
     */
    @Column(columnDefinition = "json")
    private String skills;

    @Column(name = "experience_years")
    private Integer experienceYears = 0;

    private String location;

    @Column(columnDefinition = "TEXT")
    private String bio;

    private Instant createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = Instant.now();
    }
}
