package com.example.MovieReviewSystem.controller;

import com.example.MovieReviewSystem.model.Movie;
import com.example.MovieReviewSystem.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

// REST API controller for movie search functionality.
// Returns JSON responses for AJAX calls from the frontend.
@RestController
@RequestMapping("/api/movies")
public class MovieRestController {

    @Autowired
    private MovieService movieService;

    // REST endpoint for searching movies by title, genre, or year.
    // Used by the AJAX search on the homepage.
    @GetMapping("/search")
    public List<MovieDTO> searchMovies(@RequestParam String type, @RequestParam String keyword) {
        List<Movie> movies = movieService.searchMovies(type, keyword);

        // Convert to DTO to avoid circular reference issues in JSON serialization
        return movies.stream().map(movie -> {
            MovieDTO dto = new MovieDTO();
            dto.setId(movie.getId());
            dto.setTitle(movie.getTitle());
            dto.setGenre(movie.getGenre());
            dto.setReleaseYear(movie.getReleaseYear());
            dto.setAverageRating(movie.getAverageRating());
            return dto;
        }).collect(Collectors.toList());
    }

    // Data Transfer Object for movie JSON responses.
    // Contains only the fields needed for display, avoiding lazy-loading issues.
    public static class MovieDTO {
        private Long id;
        private String title;
        private String genre;
        private int releaseYear;
        private double averageRating;

        // Getters and Setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getGenre() {
            return genre;
        }

        public void setGenre(String genre) {
            this.genre = genre;
        }

        public int getReleaseYear() {
            return releaseYear;
        }

        public void setReleaseYear(int releaseYear) {
            this.releaseYear = releaseYear;
        }

        public double getAverageRating() {
            return averageRating;
        }

        public void setAverageRating(double averageRating) {
            this.averageRating = averageRating;
        }
    }
}