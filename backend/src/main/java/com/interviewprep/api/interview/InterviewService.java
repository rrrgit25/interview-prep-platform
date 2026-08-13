package com.interviewprep.api.interview;

import com.interviewprep.api.interview.InterviewDtos.CreateSessionRequest;
import com.interviewprep.api.interview.InterviewDtos.DashboardResponse;
import com.interviewprep.api.interview.InterviewDtos.SessionResponse;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class InterviewService {
    private final InterviewSessionRepository sessions;

    public InterviewService(InterviewSessionRepository sessions) {
        this.sessions = sessions;
    }

    public DashboardResponse dashboard(String candidateEmail) {
        List<InterviewSession> all = sessions.findByCandidateEmailOrderByScheduledAtDesc(candidateEmail);
        List<SessionResponse> upcoming = all.stream()
                .filter(session -> session.getStatus() == InterviewStatus.SCHEDULED)
                .filter(session -> session.getScheduledAt().isAfter(Instant.now()))
                .sorted(Comparator.comparing(InterviewSession::getScheduledAt))
                .limit(3)
                .map(this::toResponse)
                .toList();
        List<InterviewSession> completed = all.stream()
                .filter(session -> session.getStatus() == InterviewStatus.COMPLETED).toList();
        int average = (int) completed.stream().map(InterviewSession::getScore)
                .filter(java.util.Objects::nonNull)
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
        return new DashboardResponse(completed.size(), average, 0, upcoming);
    }

    @Transactional
    public SessionResponse create(String candidateEmail, CreateSessionRequest request) {
        InterviewSession session = new InterviewSession(UUID.randomUUID(), candidateEmail, request.role(),
                request.difficulty(), request.scheduledAt());
        return toResponse(sessions.save(session));
    }

    private SessionResponse toResponse(InterviewSession session) {
        return new SessionResponse(session.getId(), session.getRole(), session.getDifficulty(),
                session.getStatus().name(), session.getScheduledAt(), session.getScore());
    }
}
