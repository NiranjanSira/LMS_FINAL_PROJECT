package com.lms.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.lms.repository.UserRepository;
import com.lms.model.User;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserRepository repo;

    @PostMapping("/login")
    public User login(@RequestBody User u) {
        User user = repo.findByUsernameAndPasswordAndActiveTrue(u.getUsername(), u.getPassword());
        if (user == null) throw new RuntimeException("Invalid credentials");
        return user;
    }
}
