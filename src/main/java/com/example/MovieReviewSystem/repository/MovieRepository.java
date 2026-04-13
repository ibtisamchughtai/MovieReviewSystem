package com.example.MovieReviewSystem.repository;

import com.example.MovieReviewSystem.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repository interface for Movie entity database operations.
// Spring Data JPA automatically implements these query methods.
public interface MovieRepository extends JpaRepository<Movie, Long> {
    // Search movies by title (case-insensitive partial match)
    List<Movie> findByTitleContainingIgnoreCase(String title);

    // Search movies by genre (case-insensitive partial match)
    List<Movie> findByGenreContainingIgnoreCase(String genre);

    // Search movies by exact release year
    List<Movie> findByReleaseYear(int year);
}