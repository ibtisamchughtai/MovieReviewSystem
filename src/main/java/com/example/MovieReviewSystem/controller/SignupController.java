package com.example.MovieReviewSystem.controller;

import com.example.MovieReviewSystem.model.User;
import com.example.MovieReviewSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

// Controller for user registration (signup) functionality.
@Controller
public class SignupController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Displays the signup page.
    @GetMapping("/signup")
    public String showSignupPage() {
        return "signup";
    }

    // Handles new user registration.
    // Validates username uniqueness, encrypts password, and creates user with ROLE_USER.
    @PostMapping("/signup")
    public String registerUser(@RequestParam String username, @RequestParam String password) {
        // Prevent duplicate usernames
        if (userRepository.existsByUsername(username)) {
            return "redirect:/signup?error";
        }

        // Create new user with encrypted password
        User newUser = new User();
        newUser.setUsername(username);
        newUser.setPassword(passwordEncoder.encode(password));
        newUser.setRole("ROLE_USER");

        userRepository.save(newUser);

        return "redirect:/login?success";
    }
}
