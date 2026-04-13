package com.example.MovieReviewSystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Main Spring Boot application class for the Movie Review and Rating System.
// This application allows users to browse movies, submit ratings and reviews,
// and enables admins to manage the movie database.
//
// Features:
// - User authentication and authorization (Spring Security)
// - Movie browsing with average ratings
// - Search by title, genre, or year
// - Review submission (rating + comment)
// - Admin dashboard for CRUD operations
//
// @author CPAN228 Final Project
@SpringBootApplication
public class MovieReviewSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(MovieReviewSystemApplication.class, args);
	}

}
