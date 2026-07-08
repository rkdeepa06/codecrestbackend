package com.codecrest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.codecrest.entity.CodingChallenge;

@Repository
public interface CodingChallengeRepository extends JpaRepository<CodingChallenge, Long> {
}
