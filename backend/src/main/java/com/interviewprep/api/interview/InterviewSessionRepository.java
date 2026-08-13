package com.interviewprep.api.interview;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

interface InterviewSessionRepository extends JpaRepository<InterviewSession, UUID> {
    List<InterviewSession> findByCandidateEmailOrderByScheduledAtDesc(String candidateEmail);
}
