package com.codecrest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.codecrest.entity.ContestRanking;

@Repository
public interface ContestRankingRepository extends JpaRepository<ContestRanking, Long> {
}
