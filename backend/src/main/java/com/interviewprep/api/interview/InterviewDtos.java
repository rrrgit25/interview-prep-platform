package com.interviewprep.api.interview;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public final class InterviewDtos {
    private InterviewDtos() {}

    public record CreateSessionRequest(
            @NotBlank String role,
            @Pattern(regexp = "BEGINNER|INTERMEDIATE|ADVANCED") String difficulty,
            @Future Instant scheduledAt) {}

    public record SessionResponse(UUID id, String role, String difficulty, String status,
                                  Instant scheduledAt, Integer score) {}

    public record DashboardResponse(int completedInterviews, int averageScore,
                                    int practiceStreak, List<SessionResponse> upcomingSessions) {}
}
