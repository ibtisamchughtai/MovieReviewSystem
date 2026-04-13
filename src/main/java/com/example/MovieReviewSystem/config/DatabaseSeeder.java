package com.example.MovieReviewSystem.config;

import com.example.MovieReviewSystem.model.Movie;
import com.example.MovieReviewSystem.model.User;
import com.example.MovieReviewSystem.repository.MovieRepository;
import com.example.MovieReviewSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

// Database seeder component that runs on application startup.
// Populates the database with default users and movies for testing/demo purposes.
@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Runs after the Spring application context is loaded.
    // Seeds default admin, test user, and movie data if they don't already exist.
    @Override
    public void run(String... args) throws Exception {
        // Create default admin user (only if not exists)
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ROLE_ADMIN");
            userRepository.save(admin);

            System.out.println("Default Admin User created: username=admin, password=admin123");
        }

        // Create default test user for trying reviews
        if (userRepository.findByUsername("testuser").isEmpty()) {
            User testUser = new User();
            testUser.setUsername("testuser");
            testUser.setPassword(passwordEncoder.encode("password"));
            testUser.setRole("ROLE_USER");
            userRepository.save(testUser);

            System.out.println("Default Regular User created: username=testuser, password=password");
        }

        // Seed popular movies into the database
        seedMovies();
    }

    // Seeds 13 popular movies into the database for demo purposes.
    // Only adds movies that don't already exist (checks by title).
    private void seedMovies() {
        createMovieIfNotExists("The Shawshank Redemption", "Drama", 1994,
            "Two imprisoned men bond over a number of years and find hope through acts of decency.");

        createMovieIfNotExists("The Matrix", "Sci-Fi", 1999,
            "A hacker discovers reality is a simulation controlled by machines.");

        createMovieIfNotExists("The Dark Knight", "Action/Crime", 2008,
            "Batman faces the Joker in a battle for Gotham's future.");

        createMovieIfNotExists("Fight Club", "Drama", 1999,
            "An insomniac forms an underground fight club with a mysterious man.");

        createMovieIfNotExists("The Prestige", "Drama/Mystery", 2006,
            "Two magicians engage in a dangerous rivalry.");

        createMovieIfNotExists("Memento", "Thriller", 2000,
            "A man with memory loss searches for his wife's killer.");

        createMovieIfNotExists("Parasite", "Thriller/Drama", 2019,
            "A poor family infiltrates a wealthy household with unexpected consequences.");

        createMovieIfNotExists("Gladiator", "Action/Drama", 2000,
            "A betrayed Roman general seeks revenge as a gladiator.");

        createMovieIfNotExists("The Social Network", "Drama", 2010,
            "The story behind Facebook's creation and conflicts.");

        createMovieIfNotExists("Blade Runner 2049", "Sci-Fi", 2017,
            "A blade runner uncovers a secret that could change society.");

        createMovieIfNotExists("Arrival", "Sci-Fi/Drama", 2016,
            "A linguist communicates with aliens to prevent global conflict.");

        createMovieIfNotExists("Dune", "Sci-Fi", 2021,
            "A young noble fights for control of a desert planet.");

        createMovieIfNotExists("Shutter Island", "Thriller", 2010,
            "A U.S. Marshal investigates a disappearance at a mental institution.");

        System.out.println("Movie seeding completed.");
    }

    // Helper method to create a movie only if it doesn't already exist.
    // Prevents duplicate entries on application restart.
    private void createMovieIfNotExists(String title, String genre, int year, String description) {
        if (movieRepository.findByTitleContainingIgnoreCase(title).isEmpty()) {
            Movie movie = new Movie();
            movie.setTitle(title);
            movie.setGenre(genre);
            movie.setReleaseYear(year);
            movie.setDescription(description);
            movieRepository.save(movie);
            System.out.println("Added movie: " + title);
        }
    }
}