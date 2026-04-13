package com.example.MovieReviewSystem.controller;

import com.example.MovieReviewSystem.model.Movie;
import com.example.MovieReviewSystem.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Main controller for movie-related web pages.
// Handles homepage, login page, and movie detail views.
@Controller
public class MovieController {

    @Autowired
    private MovieService movieService;

    // Homepage - displays all movies in a grid layout.
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("movies", movieService.getAllMovies());
        return "index";
    }

    // Login page endpoint.
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Movie detail page - shows movie info, reviews, and rating form.
    @GetMapping("/movie/{id}")
    public String viewMovie(@PathVariable Long id, Model model) {
        Movie movie = movieService.getMovieById(id);
        model.addAttribute("movie", movie);
        return "movie_detail";
    }
}