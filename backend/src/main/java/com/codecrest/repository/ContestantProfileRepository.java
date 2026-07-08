package com.codecrest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.codecrest.entity.ContestantProfile;

@Repository
public interface ContestantProfileRepository extends JpaRepository<ContestantProfile, Long> {
}
