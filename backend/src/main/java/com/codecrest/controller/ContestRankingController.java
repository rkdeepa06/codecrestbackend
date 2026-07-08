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

import com.codecrest.entity.ContestRanking;
import com.codecrest.service.ContestRankingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class ContestRankingController {

    @Autowired
    ContestRankingService ser5;

    @PostMapping("/postranking")
    public ContestRanking saveData(@Valid @RequestBody ContestRanking data) {
        return ser5.saveData(data);
    }

    @GetMapping("/getranking")
    public List<ContestRanking> getData() {
        return ser5.getAllData();
    }

    @GetMapping("/getranking/{id}")
    public ContestRanking getUserData(@PathVariable Long id) {
        return ser5.getDataById(id);
    }

    @PutMapping("/putranking/{id}")
    public ContestRanking update(@PathVariable Long id, @RequestBody ContestRanking data) {
        return ser5.update(id, data);
    }

    @DeleteMapping("/deleteranking/{id}")
    public ContestRanking delete(@PathVariable Long id) {
        return ser5.delete(id);
    }

    @PatchMapping("/patchranking/{id}")
    public ContestRanking patchUserdata(@PathVariable Long id, @RequestBody ContestRanking data) {
        return ser5.patchUser(id, data);
    }
}
