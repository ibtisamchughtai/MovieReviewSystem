package com.example.MovieReviewSystem.repository;

import com.example.MovieReviewSystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// Repository interface for User entity database operations.
// Used for authentication and user management.
public interface UserRepository extends JpaRepository<User, Long> {
    // Find user by username for login authentication
    Optional<User> findByUsername(String username);

    // Check if username already exists (for signup validation)
    boolean existsByUsername(String username);
}