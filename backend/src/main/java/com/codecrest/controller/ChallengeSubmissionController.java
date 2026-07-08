package com.codecrest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codecrest.entity.ChallengeSubmission;
import com.codecrest.service.ChallengeSubmissionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class ChallengeSubmissionController {

    @Autowired
    ChallengeSubmissionService ser6;

    @PostMapping("/postsubmission")
    public ChallengeSubmission saveData(@Valid @RequestBody ChallengeSubmission data) {
        return ser6.saveData(data);
    }

    @GetMapping("/getsubmission")
    public List<ChallengeSubmission> getData() {
        return ser6.getAllData();
    }

    @GetMapping("/getsubmission/{id}")
    public ChallengeSubmission getUserData(@PathVariable Long id) {
        return ser6.getDataById(id);
    }

    @PutMapping("/putsubmission/{id}")
    public ChallengeSubmission update(@PathVariable Long id, @RequestBody ChallengeSubmission data) {
        return ser6.update(id, data);
    }

    @DeleteMapping("/deletesubmission/{id}")
    public ChallengeSubmission delete(@PathVariable Long id) {
        return ser6.delete(id);
    }

    @PatchMapping("/patchsubmission/{id}")
    public ChallengeSubmission patchUserdata(@PathVariable Long id, @RequestBody ChallengeSubmission data) {
        return ser6.patchUser(id, data);
    }
}
