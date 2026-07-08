package com.codecrest.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class CodingChallenge {

    @Id
    @Min(value = 1, message = "Id must be greater than 0")
    @Max(value = Integer.MAX_VALUE, message = "Id exceeds maximum limit")
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(min = 2, max = 100, message = "Title must be between 2 and 100 characters")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(min = 5, max = 500, message = "Description must be between 5 and 500 characters")
    private String description;

    @NotBlank(message = "Difficulty is required")
    private String difficulty;

    private int basePoints;

    private int timeLimitMs;

    private Long setterId;

    public CodingChallenge() {
    }

    public CodingChallenge(Long id, String title, String description, String difficulty,
            int basePoints, int timeLimitMs, Long setterId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.difficulty = difficulty;
        this.basePoints = basePoints;
        this.timeLimitMs = timeLimitMs;
        this.setterId = setterId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public int getBasePoints() { return basePoints; }
    public void setBasePoints(int basePoints) { this.basePoints = basePoints; }

    public int getTimeLimitMs() { return timeLimitMs; }
    public void setTimeLimitMs(int timeLimitMs) { this.timeLimitMs = timeLimitMs; }

    public Long getSetterId() { return setterId; }
    public void setSetterId(Long setterId) { this.setterId = setterId; }
}
