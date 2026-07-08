package com.codecrest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codecrest.entity.ChallengeSubmission;
import com.codecrest.exception.ChallengeSubmissionNotFoundException;
import com.codecrest.repository.ChallengeSubmissionRepository;

@Service
public class ChallengeSubmissionService {

    @Autowired
    ChallengeSubmissionRepository rep6;

    public ChallengeSubmission saveData(ChallengeSubmission data) {
        return rep6.save(data);
    }

    public List<ChallengeSubmission> getAllData() {
        return rep6.findAll();
    }

    public ChallengeSubmission getDataById(Long id) {
        return rep6.findById(id)
                .orElseThrow(() -> new ChallengeSubmissionNotFoundException("Submission not found"));
    }

    public ChallengeSubmission update(Long id, ChallengeSubmission data) {
        ChallengeSubmission viewData = rep6.findById(id)
                .orElseThrow(() -> new ChallengeSubmissionNotFoundException("Submission not found"));
        viewData.setId(data.getId());
        viewData.setSourceCode(data.getSourceCode());
        viewData.setVerdict(data.getVerdict());
        viewData.setExecutionTimeMs(data.getExecutionTimeMs());
        viewData.setPointsEarned(data.getPointsEarned());
        viewData.setContestantId(data.getContestantId());
        viewData.setChallengeId(data.getChallengeId());
        viewData.setContestId(data.getContestId());
        viewData.setSubmittedAt(data.getSubmittedAt());
        return rep6.save(viewData);
    }

    public ChallengeSubmission delete(Long id) {
        ChallengeSubmission ent = rep6.findById(id)
                .orElseThrow(() -> new ChallengeSubmissionNotFoundException("Submission not found"));
        rep6.delete(ent);
        return ent;
    }

    public ChallengeSubmission patchUser(Long id, ChallengeSubmission data) {
        ChallengeSubmission user = rep6.findById(id)
                .orElseThrow(() -> new ChallengeSubmissionNotFoundException("Submission not found"));

        if (data.getSourceCode() != null)
            user.setSourceCode(data.getSourceCode());

        if (data.getVerdict() != null)
            user.setVerdict(data.getVerdict());

        if (data.getSubmittedAt() != null)
            user.setSubmittedAt(data.getSubmittedAt());

        if (data.getContestantId() != null)
            user.setContestantId(data.getContestantId());

        if (data.getChallengeId() != null)
            user.setChallengeId(data.getChallengeId());

        if (data.getContestId() != null)
            user.setContestId(data.getContestId());

        return rep6.save(user);
    }
}
