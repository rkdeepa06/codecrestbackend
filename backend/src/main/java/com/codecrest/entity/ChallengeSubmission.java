package com.codecrest.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class ChallengeSubmission {

    @Id
    @Min(value = 1, message = "Id must be greater than 0")
    @Max(value = Integer.MAX_VALUE, message = "Id exceeds maximum limit")
    private Long id;

    @NotBlank(message = "Source code is required")
    private String sourceCode;

    @NotBlank(message = "Verdict is required")
    private String verdict;

    private int executionTimeMs;

    private int pointsEarned;

    private Long contestantId;

    private Long challengeId;

    private Long contestId;

    @NotBlank(message = "Submitted date is required")
    private String submittedAt;

    public ChallengeSubmission() {
    }

    public ChallengeSubmission(Long id, String sourceCode, String verdict, int executionTimeMs,
            int pointsEarned, Long contestantId, Long challengeId, Long contestId, String submittedAt) {
        this.id = id;
        this.sourceCode = sourceCode;
        this.verdict = verdict;
        this.executionTimeMs = executionTimeMs;
        this.pointsEarned = pointsEarned;
        this.contestantId = contestantId;
        this.challengeId = challengeId;
        this.contestId = contestId;
        this.submittedAt = submittedAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSourceCode() { return sourceCode; }
    public void setSourceCode(String sourceCode) { this.sourceCode = sourceCode; }

    public String getVerdict() { return verdict; }
    public void setVerdict(String verdict) { this.verdict = verdict; }

    public int getExecutionTimeMs() { return executionTimeMs; }
    public void setExecutionTimeMs(int executionTimeMs) { this.executionTimeMs = executionTimeMs; }

    public int getPointsEarned() { return pointsEarned; }
    public void setPointsEarned(int pointsEarned) { this.pointsEarned = pointsEarned; }

    public Long getContestantId() { return contestantId; }
    public void setContestantId(Long contestantId) { this.contestantId = contestantId; }

    public Long getChallengeId() { return challengeId; }
    public void setChallengeId(Long challengeId) { this.challengeId = challengeId; }

    public Long getContestId() { return contestId; }
    public void setContestId(Long contestId) { this.contestId = contestId; }

    public String getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(String submittedAt) { this.submittedAt = submittedAt; }
}
