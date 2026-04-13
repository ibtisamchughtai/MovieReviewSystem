package com.example.MovieReviewSystem.controller;

import com.example.MovieReviewSystem.model.Movie;
import com.example.MovieReviewSystem.model.Review;
import com.example.MovieReviewSystem.model.User;
import com.example.MovieReviewSystem.repository.MovieRepository;
import com.example.MovieReviewSystem.repository.ReviewRepository;
import com.example.MovieReviewSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

// Controller for handling user review submissions.
@Controller
public class ReviewController {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private UserRepository userRepository;

    // Handles review submission from authenticated users.
    // Creates a new review linking the user, movie, rating, and comment.
    @PostMapping("/review/add")
    public String addReview(@RequestParam Long movieId, @RequestParam int rating, @RequestParam String comment) {

        // Get the currently logged-in user from Spring Security context
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        // Redirect to login if user is not authenticated
        if (auth == null || auth.getName() == null) {
            return "redirect:/login";
        }

        User user = userRepository.findByUsername(auth.getName()).orElse(null);
        Movie movie = movieRepository.findById(movieId).orElse(null);

        // Only save review if both user and movie exist
        if (user != null && movie != null) {
            Review review = new Review();
            review.setRating(rating);
            review.setComment(comment);
            review.setUser(user);
            review.setMovie(movie);
            reviewRepository.save(review);
        }

        return "redirect:/movie/" + movieId;
    }
}