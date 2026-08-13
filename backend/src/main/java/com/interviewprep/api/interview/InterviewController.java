package com.interviewprep.api.interview;

import com.interviewprep.api.interview.InterviewDtos.CreateSessionRequest;
import com.interviewprep.api.interview.InterviewDtos.DashboardResponse;
import com.interviewprep.api.interview.InterviewDtos.SessionResponse;
import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class InterviewController {
    private static final String DEMO_EMAIL = "candidate@example.com";
    private final InterviewService interviews;

    public InterviewController(InterviewService interviews) {
        this.interviews = interviews;
    }

    @GetMapping("/dashboard")
    DashboardResponse dashboard(@RequestHeader(value = "X-Demo-User", required = false) String demoUser) {
        return interviews.dashboard(demoUser == null ? DEMO_EMAIL : demoUser);
    }

    @PostMapping("/interview-sessions")
    ResponseEntity<SessionResponse> create(@RequestHeader(value = "X-Demo-User", required = false) String demoUser,
            @Valid @RequestBody CreateSessionRequest request) {
        SessionResponse created = interviews.create(demoUser == null ? DEMO_EMAIL : demoUser, request);
        return ResponseEntity.created(URI.create("/api/v1/interview-sessions/" + created.id())).body(created);
    }
}
