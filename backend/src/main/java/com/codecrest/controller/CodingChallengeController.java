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

import com.codecrest.entity.CodingChallenge;
import com.codecrest.service.CodingChallengeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class CodingChallengeController {

    @Autowired
    CodingChallengeService ser2;

    @PostMapping("/postchallenge")
    public CodingChallenge saveData(@Valid @RequestBody CodingChallenge data) {
        return ser2.saveData(data);
    }

    @GetMapping("/getchallenge")
    public List<CodingChallenge> getData() {
        return ser2.getAllData();
    }

    @GetMapping("/getchallenge/{id}")
    public CodingChallenge getUserData(@PathVariable Long id) {
        return ser2.getDataById(id);
    }

    @PutMapping("/putchallenge/{id}")
    public CodingChallenge update(@PathVariable Long id, @RequestBody CodingChallenge data) {
        return ser2.update(id, data);
    }

    @DeleteMapping("/deletechallenge/{id}")
    public CodingChallenge delete(@PathVariable Long id) {
        return ser2.delete(id);
    }

    @PatchMapping("/patchchallenge/{id}")
    public CodingChallenge patchUserdata(@PathVariable Long id, @RequestBody CodingChallenge data) {
        return ser2.patchUser(id, data);
    }
}
