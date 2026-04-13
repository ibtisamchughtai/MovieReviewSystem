package com.example.MovieReviewSystem.repository;

import com.example.MovieReviewSystem.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repository interface for Review entity database operations.
public interface ReviewRepository extends JpaRepository<Review, Long> {
    // Get all reviews for a specific movie (used for average rating calculation)
    List<Review> findByMovieId(Long movieId);
}