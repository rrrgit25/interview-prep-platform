CREATE TABLE interview_sessions (
  id UUID PRIMARY KEY,
  candidate_email VARCHAR(320) NOT NULL,
  role VARCHAR(120) NOT NULL,
  difficulty VARCHAR(20) NOT NULL,
  status VARCHAR(20) NOT NULL,
  scheduled_at TIMESTAMP WITH TIME ZONE NOT NULL,
  completed_at TIMESTAMP WITH TIME ZONE,
  score INTEGER
);

CREATE TABLE interview_answers (
  id UUID PRIMARY KEY,
  session_id UUID NOT NULL REFERENCES interview_sessions(id) ON DELETE CASCADE,
  question_text VARCHAR(2000) NOT NULL,
  answer_text VARCHAR(10000) NOT NULL,
  score INTEGER,
  feedback VARCHAR(4000),
  created_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE INDEX idx_interview_sessions_candidate_status
  ON interview_sessions(candidate_email, status);
