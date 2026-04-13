package com.example.MovieReviewSystem.model;

import jakarta.persistence.*;

import java.util.List;

// User entity representing registered users in the system.
// Supports role-based access control (USER and ADMIN roles).
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Ensures each username is unique across the system
    @Column(unique = true, nullable = false)
    private String username;

    // Stored as BCrypt hash for security
    @Column(nullable = false)
    private String password;

    // Spring Security role: "ROLE_USER" or "ROLE_ADMIN"
    @Column(nullable = false)
    private String role;

    // One user can write multiple reviews
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Review> reviews;

    // Constructors - No - args
    public User() {
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}