package com.interviewprep.api.interview;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "interview_sessions")
public class InterviewSession {
    @Id
    private UUID id;
    @Column(name = "candidate_email", nullable = false)
    private String candidateEmail;
    @Column(nullable = false)
    private String role;
    @Column(nullable = false)
    private String difficulty;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InterviewStatus status;
    @Column(name = "scheduled_at", nullable = false)
    private Instant scheduledAt;
    @Column(name = "completed_at")
    private Instant completedAt;
    private Integer score;

    protected InterviewSession() {}

    public InterviewSession(UUID id, String candidateEmail, String role, String difficulty, Instant scheduledAt) {
        this.id = id;
        this.candidateEmail = candidateEmail;
        this.role = role;
        this.difficulty = difficulty;
        this.scheduledAt = scheduledAt;
        this.status = InterviewStatus.SCHEDULED;
    }

    public UUID getId() { return id; }
    public String getRole() { return role; }
    public String getDifficulty() { return difficulty; }
    public InterviewStatus getStatus() { return status; }
    public Instant getScheduledAt() { return scheduledAt; }
    public Integer getScore() { return score; }
}
