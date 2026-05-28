package com.submanager.submangerapp.service;

import com.submanager.submangerapp.entity.User;
import com.submanager.submangerapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    // Signup
    public User register(User user) {

        if (repository.findByEmail(user.getEmail()) != null) {
            throw new RuntimeException("Email already exists");
        }

        return repository.save(user);
    }

    // Login
    public String login(String email, String password) {

        User user = repository.findByEmail(email);

        if (user == null) {
            return "User not found";
        }

        if (!user.getPassword().equals(password)) {
            return "Invalid password";
        }

        return "Login successful";
    }
}
