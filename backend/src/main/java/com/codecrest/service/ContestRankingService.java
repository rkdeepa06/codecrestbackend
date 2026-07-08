package com.codecrest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codecrest.entity.ContestRanking;
import com.codecrest.exception.ContestRankingNotFoundException;
import com.codecrest.repository.ContestRankingRepository;

@Service
public class ContestRankingService {

    @Autowired
    ContestRankingRepository rep5;

    public ContestRanking saveData(ContestRanking data) {
        return rep5.save(data);
    }

    public List<ContestRanking> getAllData() {
        return rep5.findAll();
    }

    public ContestRanking getDataById(Long id) {
        return rep5.findById(id)
                .orElseThrow(() -> new ContestRankingNotFoundException("Ranking not found"));
    }

    public ContestRanking update(Long id, ContestRanking data) {
        ContestRanking viewData = rep5.findById(id)
                .orElseThrow(() -> new ContestRankingNotFoundException("Ranking not found"));
        viewData.setId(data.getId());
        viewData.setContestId(data.getContestId());
        viewData.setContestantId(data.getContestantId());
        viewData.setCurrentScore(data.getCurrentScore());
        viewData.setPenaltyTime(data.getPenaltyTime());
        viewData.setLocalRank(data.getLocalRank());
        return rep5.save(viewData);
    }

    public ContestRanking delete(Long id) {
        ContestRanking ent = rep5.findById(id)
                .orElseThrow(() -> new ContestRankingNotFoundException("Ranking not found"));
        rep5.delete(ent);
        return ent;
    }

    public ContestRanking patchUser(Long id, ContestRanking data) {
        ContestRanking user = rep5.findById(id)
                .orElseThrow(() -> new ContestRankingNotFoundException("Ranking not found"));

        if (data.getContestId() != null)
            user.setContestId(data.getContestId());

        if (data.getContestantId() != null)
            user.setContestantId(data.getContestantId());

        return rep5.save(user);
    }
}
