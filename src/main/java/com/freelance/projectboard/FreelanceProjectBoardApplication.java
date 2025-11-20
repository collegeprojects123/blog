package com.freelance.projectboard;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application for Freelance ProjectBoard
 * 
 * Features:
 * - Project CRUD operations with JPA/Hibernate
 * - Advanced filtering by category, status, budget range
 * - Bidding system with one bid per freelancer
 * - Bid count and minimum bid statistics
 * - Status-based bid restrictions (OPEN/ASSIGNED/CLOSED)
 * - Filter projects by bid count
 * - Thymeleaf MVC views with Bootstrap styling
 * 
 * @author Advanced Java Programming
 */
@SpringBootApplication
public class FreelanceProjectBoardApplication {

    public static void main(String[] args) {
        SpringApplication.run(FreelanceProjectBoardApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("Freelance ProjectBoard Started!");
        System.out.println("========================================");
        System.out.println("Application URL: http://localhost:8080");
        System.out.println("H2 Console URL: http://localhost:8080/h2-console");
        System.out.println("========================================\n");
    }
}
