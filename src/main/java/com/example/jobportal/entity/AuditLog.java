package com.example.jobportal.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "audit_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * user who performed the action (may be null for system actions)
     */
    @ManyToOne
    @JoinColumn(name = "actor_user_id")
    private User actorUser;

    /**
     * e.g. APPROVE_COMPANY, REJECT_COMPANY, DELETE_JOB
     */
    private String action;

    /**
     * target_type describes the entity acted on (COMPANY, JOB, USER)
     */
    @Column(name = "target_type")
    private String targetType;

    /**
     * id of the target (company id, job id, user id, etc.)
     */
    @Column(name = "target_id")
    private Long targetId;

    /**
     * JSON or TEXT with additional details (old/new values, reason, etc.)
     */
    @Column(columnDefinition = "json")
    private String details;

    private Instant createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = Instant.now();
    }
}
