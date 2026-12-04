package com.chronos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Marks this class as the starting point of the Spring Boot application.
// Spring Boot automatically configures the application and its components.
@SpringBootApplication
public class ChronosApplication {

    // Main method: runs when the application starts.
    public static void main(String[] args) {

        // Starts the Spring Boot application.
        SpringApplication.run(
            ChronosApplication.class, args
        );
    }
}

