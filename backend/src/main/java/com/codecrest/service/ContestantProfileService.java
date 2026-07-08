package com.codecrest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codecrest.entity.ContestantProfile;
import com.codecrest.exception.ContestantProfileNotFoundException;
import com.codecrest.repository.ContestantProfileRepository;

@Service
public class ContestantProfileService {

    @Autowired
    ContestantProfileRepository rep3;

    public ContestantProfile saveData(ContestantProfile data) {
        return rep3.save(data);
    }

    public List<ContestantProfile> getAllData() {
        return rep3.findAll();
    }

    public ContestantProfile getDataById(Long id) {
        return rep3.findById(id)
                .orElseThrow(() -> new ContestantProfileNotFoundException("Profile not found"));
    }

    public ContestantProfile update(Long id, ContestantProfile data) {
        ContestantProfile viewData = rep3.findById(id)
                .orElseThrow(() -> new ContestantProfileNotFoundException("Profile not found"));
        viewData.setId(data.getId());
        viewData.setUsername(data.getUsername());
        viewData.setBio(data.getBio());
        viewData.setTotalPoints(data.getTotalPoints());
        viewData.setGlobalRank(data.getGlobalRank());
        viewData.setAccountStatus(data.getAccountStatus());
        viewData.setUserId(data.getUserId());
        return rep3.save(viewData);
    }

    public ContestantProfile delete(Long id) {
        ContestantProfile ent = rep3.findById(id)
                .orElseThrow(() -> new ContestantProfileNotFoundException("Profile not found"));
        rep3.delete(ent);
        return ent;
    }

    public ContestantProfile patchUser(Long id, ContestantProfile data) {
        ContestantProfile user = rep3.findById(id)
                .orElseThrow(() -> new ContestantProfileNotFoundException("Profile not found"));

        if (data.getUsername() != null)
            user.setUsername(data.getUsername());

        if (data.getBio() != null)
            user.setBio(data.getBio());

        if (data.getAccountStatus() != null)
            user.setAccountStatus(data.getAccountStatus());

        if (data.getUserId() != null)
            user.setUserId(data.getUserId());

        return rep3.save(user);
    }
}
