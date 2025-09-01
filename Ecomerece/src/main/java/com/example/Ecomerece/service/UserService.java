package com.example.Ecomerece.service;

import com.example.Ecomerece.model.User;
import com.example.Ecomerece.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Save User
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // Get all Users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Find User by Email
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
