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

import com.codecrest.entity.ProgrammingContest;
import com.codecrest.service.ProgrammingContestService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class ProgrammingContestController {

    @Autowired
    ProgrammingContestService ser4;

    @PostMapping("/postcontest")
    public ProgrammingContest saveData(@Valid @RequestBody ProgrammingContest data) {
        return ser4.saveData(data);
    }

    @GetMapping("/getcontest")
    public List<ProgrammingContest> getData() {
        return ser4.getAllData();
    }

    @GetMapping("/getcontest/{id}")
    public ProgrammingContest getUserData(@PathVariable Long id) {
        return ser4.getDataById(id);
    }

    @PutMapping("/putcontest/{id}")
    public ProgrammingContest update(@PathVariable Long id, @RequestBody ProgrammingContest data) {
        return ser4.update(id, data);
    }

    @DeleteMapping("/deletecontest/{id}")
    public ProgrammingContest delete(@PathVariable Long id) {
        return ser4.delete(id);
    }

    @PatchMapping("/patchcontest/{id}")
    public ProgrammingContest patchUserdata(@PathVariable Long id, @RequestBody ProgrammingContest data) {
        return ser4.patchUser(id, data);
    }
}
