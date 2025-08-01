package com.example.fitness.service;

import com.example.fitness.dto.LoginRequest;
import com.example.fitness.dto.RegisterRequest;
import com.example.fitness.model.User;
import com.example.fitness.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public String register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return "Email already in use!";
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); 
        user.setAge(request.getAge());
        user.setGender(request.getGender());

        userRepository.save(user);
        return "User registered successfully!";
    }

    public String login(LoginRequest request) {
        return userRepository.findByEmail(request.getEmail())
                .map(user -> {
                    if (user.getPassword().equals(request.getPassword())) {
                        return "Login successful!";
                    } else {
                        return "Invalid password.";
                    }
                })
                .orElse("User not found.");
    }

    public String updateName(String email, String newName) {
    return userRepository.findByEmail(email)
        .map(user -> {
            user.setName(newName);
            userRepository.save(user);
            return "Name updated successfully to: " + newName;
        })
        .orElse("User with email " + email + " not found.");
}
}
