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

import com.codecrest.entity.ContestantProfile;
import com.codecrest.service.ContestantProfileService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class ContestantProfileController {

    @Autowired
    ContestantProfileService ser3;

    @PostMapping("/postprofile")
    public ContestantProfile saveData(@Valid @RequestBody ContestantProfile data) {
        return ser3.saveData(data);
    }

    @GetMapping("/getprofile")
    public List<ContestantProfile> getData() {
        return ser3.getAllData();
    }

    @GetMapping("/getprofile/{id}")
    public ContestantProfile getUserData(@PathVariable Long id) {
        return ser3.getDataById(id);
    }

    @PutMapping("/putprofile/{id}")
    public ContestantProfile update(@PathVariable Long id, @RequestBody ContestantProfile data) {
        return ser3.update(id, data);
    }

    @DeleteMapping("/deleteprofile/{id}")
    public ContestantProfile delete(@PathVariable Long id) {
        return ser3.delete(id);
    }

    @PatchMapping("/patchprofile/{id}")
    public ContestantProfile patchUserdata(@PathVariable Long id, @RequestBody ContestantProfile data) {
        return ser3.patchUser(id, data);
    }
}
