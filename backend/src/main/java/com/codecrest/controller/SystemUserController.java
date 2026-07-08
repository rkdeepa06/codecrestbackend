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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.codecrest.entity.SystemUser;
import com.codecrest.service.SystemUserService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import java.util.HashMap;
import java.util.Map;

import com.codecrest.security.JwtService;
@RestController
@RequestMapping("/auth")
public class SystemUserController {


        @Autowired
    SystemUserService ser1;
    @Autowired
JwtService jwtService;

@Autowired
AuthenticationManager authenticationManager;


    @PostMapping("/get/id")
   //@PreAuthorize("hasRole("admin")")only admin can use(more than one can give in hasrole)
    public String generateTokens(@RequestParam("id")String id){
        return ser1.generateToken(id);
    }


    @PostMapping("/postuser")
    public SystemUser saveData(@Valid @RequestBody SystemUser data) {
        return ser1.saveData(data);
    }
    @PostMapping("/login")
public ResponseEntity<?> login(@RequestBody SystemUser user) {
    try {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        user.getPassword()));

        String token = jwtService.generateToken(user.getUsername());
        SystemUser dbUser = ser1.findByUsername(user.getUsername());

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Login Successful");
        response.put("token", token);
        if (dbUser != null) {
            response.put("role", dbUser.getRole());
        }

        return ResponseEntity.ok(response);

    } catch (BadCredentialsException e) {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Invalid Username or Password");

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }
}

    @GetMapping("/getuser")
    public List<SystemUser> getData() {
        return ser1.getAllData();
    }

    @GetMapping("/getuser/{id}")
    public SystemUser getUserData(@PathVariable Long id) {
        return ser1.getDataById(id);
    }

    @PutMapping("/putuser/{id}")
    public SystemUser update(@PathVariable Long id, @RequestBody SystemUser data) {
        return ser1.update(id, data);
    }

    @DeleteMapping("/deleteuser/{id}")
    public SystemUser delete(@PathVariable Long id) {
        return ser1.delete(id);
    }

    @PatchMapping("/patchuser/{id}")
    public SystemUser patchUserdata(@PathVariable Long id, @RequestBody SystemUser data) {
        return ser1.patchUser(id, data);
    
    }
}
