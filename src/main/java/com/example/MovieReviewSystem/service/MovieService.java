package com.example.MovieReviewSystem.service;

import com.example.MovieReviewSystem.model.Movie;
import com.example.MovieReviewSystem.model.Review;
import com.example.MovieReviewSystem.repository.MovieRepository;
import com.example.MovieReviewSystem.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Service layer for movie-related business logic.
// Handles movie retrieval, search operations, and average rating calculations.
@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    // Retrieves all movies with calculated average ratings.
    public List<Movie> getAllMovies() {
        List<Movie> movies = movieRepository.findAll();
        for (Movie movie : movies) {
            calculateAndSetAverage(movie);
        }
        return movies;
    }

    // Retrieves a single movie by ID with calculated average rating.
    public Movie getMovieById(Long id) {
        Optional<Movie> movieOpt = movieRepository.findById(id);
        if (movieOpt.isPresent()) {
            Movie movie = movieOpt.get();
            calculateAndSetAverage(movie);
            return movie;
        }
        return null;
    }

    // Calculates average rating from all reviews and sets it on the movie object.
    // Rating is rounded to 1 decimal place.
    private void calculateAndSetAverage(Movie movie) {
        List<Review> reviews = reviewRepository.findByMovieId(movie.getId());
        if (reviews.isEmpty()) {
            movie.setAverageRating(0.0);
            return;
        }

        double total = 0;
        for (Review review : reviews) {
            total += review.getRating();
        }

        double average = total / reviews.size();
        movie.setAverageRating(Math.round(average * 10.0) / 10.0);
    }

    // Searches movies by title, genre, or release year.
    // @param type The search type: "title", "genre", or "year"
    // @param keyword The search keyword/value
    // @return List of matching movies with calculated average ratings
    public List<Movie> searchMovies(String type, String keyword) {
        List<Movie> movies;

        if ("title".equalsIgnoreCase(type)) {
            movies = movieRepository.findByTitleContainingIgnoreCase(keyword);
        } else if ("genre".equalsIgnoreCase(type)) {
            movies = movieRepository.findByGenreContainingIgnoreCase(keyword);
        } else if ("year".equalsIgnoreCase(type)) {
            try {
                int year = Integer.parseInt(keyword);
                movies = movieRepository.findByReleaseYear(year);
            } catch (NumberFormatException e) {
                // Invalid year format - return empty list
                return List.of();
            }
        } else {
            movies = movieRepository.findAll();
        }

        // Calculate average ratings for search results
        for (Movie movie : movies) {
            calculateAndSetAverage(movie);
        }

        return movies;
    }
}