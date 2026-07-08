package com.codecrest.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class ContestantProfile {

    @Id
    @Min(value = 1, message = "Id must be greater than 0")
    @Max(value = Integer.MAX_VALUE, message = "Id exceeds maximum limit")
    private Long id;

    @NotBlank(message = "Username is required")
    @Size(min = 2, max = 20, message = "Username must be between 2 and 20 characters")
    private String username;

    @Size(min = 2, max = 200, message = "Bio must be between 2 and 200 characters")
    private String bio;

    private int totalPoints;

    private int globalRank;

    @NotBlank(message = "Account status is required")
    private String accountStatus;

    private Long userId;

    public ContestantProfile() {
    }

    public ContestantProfile(Long id, String username, String bio, int totalPoints,
            int globalRank, String accountStatus, Long userId) {
        this.id = id;
        this.username = username;
        this.bio = bio;
        this.totalPoints = totalPoints;
        this.globalRank = globalRank;
        this.accountStatus = accountStatus;
        this.userId = userId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public int getTotalPoints() { return totalPoints; }
    public void setTotalPoints(int totalPoints) { this.totalPoints = totalPoints; }

    public int getGlobalRank() { return globalRank; }
    public void setGlobalRank(int globalRank) { this.globalRank = globalRank; }

    public String getAccountStatus() { return accountStatus; }
    public void setAccountStatus(String accountStatus) { this.accountStatus = accountStatus; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}
