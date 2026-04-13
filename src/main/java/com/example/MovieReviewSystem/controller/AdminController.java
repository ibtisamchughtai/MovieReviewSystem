package com.example.MovieReviewSystem.controller;

import com.example.MovieReviewSystem.model.Movie;
import com.example.MovieReviewSystem.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

// Controller for admin-only movie management operations.
// Requires ROLE_ADMIN to access (configured in SecurityConfig).
@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private MovieRepository movieRepository;

    // Admin dashboard page showing all movies and management forms.
    @GetMapping("/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("movies", movieRepository.findAll());
        return "admin_dashboard";
    }

    // Handles adding a new movie to the database.
    @PostMapping("/movie/add")
    public String addMovie(@ModelAttribute Movie movie) {
        movieRepository.save(movie);
        return "redirect:/admin/dashboard";
    }

    // Handles deleting a movie by ID.
    // Also deletes all associated reviews due to cascade.
    @PostMapping("/movie/delete/{id}")
    public String deleteMovie(@PathVariable Long id) {
        movieRepository.deleteById(id);
        return "redirect:/admin/dashboard";
    }
}