package com.codecrest.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Entity
public class ContestRanking {

    @Id
    @Min(value = 1, message = "Id must be greater than 0")
    @Max(value = Integer.MAX_VALUE, message = "Id exceeds maximum limit")
    private Long id;

    private Long contestId;

    private Long contestantId;

    private int currentScore;

    private int penaltyTime;

    private int localRank;

    public ContestRanking() {
    }

    public ContestRanking(Long id, Long contestId, Long contestantId,
            int currentScore, int penaltyTime, int localRank) {
        this.id = id;
        this.contestId = contestId;
        this.contestantId = contestantId;
        this.currentScore = currentScore;
        this.penaltyTime = penaltyTime;
        this.localRank = localRank;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getContestId() { return contestId; }
    public void setContestId(Long contestId) { this.contestId = contestId; }

    public Long getContestantId() { return contestantId; }
    public void setContestantId(Long contestantId) { this.contestantId = contestantId; }

    public int getCurrentScore() { return currentScore; }
    public void setCurrentScore(int currentScore) { this.currentScore = currentScore; }

    public int getPenaltyTime() { return penaltyTime; }
    public void setPenaltyTime(int penaltyTime) { this.penaltyTime = penaltyTime; }

    public int getLocalRank() { return localRank; }
    public void setLocalRank(int localRank) { this.localRank = localRank; }
}
