package com.codecrest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codecrest.entity.CodingChallenge;
import com.codecrest.exception.CodingChallengeNotFoundException;
import com.codecrest.repository.CodingChallengeRepository;

@Service
public class CodingChallengeService {

    @Autowired
    CodingChallengeRepository rep2;

    public CodingChallenge saveData(CodingChallenge data) {
        return rep2.save(data);
    }

    public List<CodingChallenge> getAllData() {
        return rep2.findAll();
    }

    public CodingChallenge getDataById(Long id) {
        return rep2.findById(id)
                .orElseThrow(() -> new CodingChallengeNotFoundException("Challenge not found"));
    }

    public CodingChallenge update(Long id, CodingChallenge data) {
        CodingChallenge viewData = rep2.findById(id)
                .orElseThrow(() -> new CodingChallengeNotFoundException("Challenge not found"));
        viewData.setId(data.getId());
        viewData.setTitle(data.getTitle());
        viewData.setDescription(data.getDescription());
        viewData.setDifficulty(data.getDifficulty());
        viewData.setBasePoints(data.getBasePoints());
        viewData.setTimeLimitMs(data.getTimeLimitMs());
        viewData.setSetterId(data.getSetterId());
        return rep2.save(viewData);
    }

    public CodingChallenge delete(Long id) {
        CodingChallenge ent = rep2.findById(id)
                .orElseThrow(() -> new CodingChallengeNotFoundException("Challenge not found"));
        rep2.delete(ent);
        return ent;
    }

    public CodingChallenge patchUser(Long id, CodingChallenge data) {
        CodingChallenge user = rep2.findById(id)
                .orElseThrow(() -> new CodingChallengeNotFoundException("Challenge not found"));

        if (data.getTitle() != null)
            user.setTitle(data.getTitle());

        if (data.getDescription() != null)
            user.setDescription(data.getDescription());

        if (data.getDifficulty() != null)
            user.setDifficulty(data.getDifficulty());

        if (data.getSetterId() != null)
            user.setSetterId(data.getSetterId());

        return rep2.save(user);
    }
}
