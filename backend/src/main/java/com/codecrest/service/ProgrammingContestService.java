package com.codecrest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codecrest.entity.ProgrammingContest;
import com.codecrest.exception.ProgrammingContestNotFoundException;
import com.codecrest.repository.ProgrammingContestRepository;

@Service
public class ProgrammingContestService {

    @Autowired
    ProgrammingContestRepository rep4;

    public ProgrammingContest saveData(ProgrammingContest data) {
        return rep4.save(data);
    }

    public List<ProgrammingContest> getAllData() {
        return rep4.findAll();
    }

    public ProgrammingContest getDataById(Long id) {
        return rep4.findById(id)
                .orElseThrow(() -> new ProgrammingContestNotFoundException("Contest not found"));
    }

    public ProgrammingContest update(Long id, ProgrammingContest data) {
        ProgrammingContest viewData = rep4.findById(id)
                .orElseThrow(() -> new ProgrammingContestNotFoundException("Contest not found"));
        viewData.setId(data.getId());
        viewData.setTitle(data.getTitle());
        viewData.setStartTime(data.getStartTime());
        viewData.setEndTime(data.getEndTime());
        viewData.setCapacity(data.getCapacity());
        viewData.setStatus(data.getStatus());
        return rep4.save(viewData);
    }

    public ProgrammingContest delete(Long id) {
        ProgrammingContest ent = rep4.findById(id)
                .orElseThrow(() -> new ProgrammingContestNotFoundException("Contest not found"));
        rep4.delete(ent);
        return ent;
    }

    public ProgrammingContest patchUser(Long id, ProgrammingContest data) {
        ProgrammingContest user = rep4.findById(id)
                .orElseThrow(() -> new ProgrammingContestNotFoundException("Contest not found"));

        if (data.getTitle() != null)
            user.setTitle(data.getTitle());

        if (data.getStartTime() != null)
            user.setStartTime(data.getStartTime());

        if (data.getEndTime() != null)
            user.setEndTime(data.getEndTime());

        if (data.getStatus() != null)
            user.setStatus(data.getStatus());

        return rep4.save(user);
    }
}
