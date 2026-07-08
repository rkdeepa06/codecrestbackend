package com.codecrest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.codecrest.entity.ProgrammingContest;

@Repository
public interface ProgrammingContestRepository extends JpaRepository<ProgrammingContest, Long> {
}
