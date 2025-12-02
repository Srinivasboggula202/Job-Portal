package com.example.jobportal.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "recruiter_profiles")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class RecruiterProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * 1:1 mapping: one User -> one RecruiterProfile
     * user_id is unique in DB (enforced by uniqueness on join column)
     */
    @OneToOne(optional = false)
    @JoinColumn(name = "user_id", unique = true, nullable = false)
    private User user;

    /**
     * Many recruiters may belong to one company -> ManyToOne
     * company may be null if recruiter hasn't linked to a company yet
     */
    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    @Column(name = "job_title")
    private String jobTitle;

    private String phone;

    @Column(columnDefinition = "TEXT")
    private String bio;

    private Instant createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = Instant.now();
    }
}

