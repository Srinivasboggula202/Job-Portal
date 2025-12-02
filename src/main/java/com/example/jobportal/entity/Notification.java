package com.example.jobportal.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Many notifications belong to one user.
     */
    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    /**
     * e.g. JOB_APPLIED, COMPANY_APPROVED, MESSAGE
     */
    private String type;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String message;

    @Column(length = 1024)
    private String link;

    @Column(name = "is_read")
    private Boolean isRead = false;

    private Instant createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = Instant.now();
    }
}
