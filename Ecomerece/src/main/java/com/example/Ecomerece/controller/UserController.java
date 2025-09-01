package com.example.Ecomerece.controller;

import com.example.Ecomerece.model.User;
import com.example.Ecomerece.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // नया user save करने के लिए
    @PostMapping("/register")
    public User registerUser(@RequestBody User user) {
        return userRepository.save(user);
    }

    // सारे users देखने के लिए
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
