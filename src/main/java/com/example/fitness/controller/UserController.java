package com.example.fitness.controller;

import com.example.fitness.dto.LoginRequest;
import com.example.fitness.dto.RegisterRequest;
import com.example.fitness.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        String result = userService.register(request);
        if (result.equals("User registered successfully!")) {
            return "Registration successful. Welcome to your fitness dashboard!";
        }
        return result;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        String result = userService.login(request);
        if (result.equals("Login successful!")) {
            return "Login successful. Welcome to your fitness dashboard!";
        }
        return result;
    }

    @PutMapping("/update-name/{email}")
    public String updateName(@PathVariable String email, @RequestParam String newName) {
    return userService.updateName(email, newName);
}


    @GetMapping("/dashboard")
    public String dashboard() {
        return "Welcome to your fitness dashboard!"; 
    }
}
