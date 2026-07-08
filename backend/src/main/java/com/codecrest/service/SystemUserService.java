package com.codecrest.service;

import java.security.Key;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.codecrest.entity.SystemUser;
import com.codecrest.exception.SystemUserNotFoundException;
import com.codecrest.repository.SystemUserRepository;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class SystemUserService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.exp}")
    private Long exp;

    @Autowired
    SystemUserRepository rep1;

    @Autowired
    public PasswordEncoder passwordEncode;

    public SystemUser saveData(SystemUser data) {
        String BcryptPass = passwordEncode.encode(data.getPassword());
        data.setPassword(BcryptPass);
        return rep1.save(data);
    }

    public SystemUser findByUsername(String username) {
        return rep1.findByUsername(username).orElse(null);
    }

    public List<SystemUser> getAllData() {
        return rep1.findAll();
    }

    public SystemUser getDataById(Long id) {
        return rep1.findById(id)
                .orElseThrow(() -> new SystemUserNotFoundException("User not found"));
    }

    public SystemUser update(Long id, SystemUser data) {
        SystemUser viewData = rep1.findById(id)
                .orElseThrow(() -> new SystemUserNotFoundException("User not found"));
        viewData.setId(data.getId());
        viewData.setUsername(data.getUsername());
        viewData.setPassword(passwordEncode.encode(data.getPassword()));
        viewData.setRole(data.getRole());
        return rep1.save(viewData);
    }

    public SystemUser delete(Long id) {
        SystemUser ent = rep1.findById(id)
                .orElseThrow(() -> new SystemUserNotFoundException("User not found"));
        rep1.delete(ent);
        return ent;
    }

    public SystemUser patchUser(Long id, SystemUser data) {
        SystemUser user = rep1.findById(id)
                .orElseThrow(() -> new SystemUserNotFoundException("User not found"));

        if (data.getUsername() != null)
            user.setUsername(data.getUsername());

        if (data.getPassword() != null)
            user.setPassword(passwordEncode.encode(data.getPassword()));

        if (data.getRole() != null)
            user.setRole(data.getRole());

        return rep1.save(user);
    }

    public String generateToken(String id) {
        return Jwts.builder()
                .subject(id)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + exp))
                .signWith(getKeys())
                .compact();
    }

    private Key getKeys() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }
}