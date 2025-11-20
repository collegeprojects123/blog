package com.freelance.projectboard.config;

import com.freelance.projectboard.model.Bid;
import com.freelance.projectboard.model.Project;
import com.freelance.projectboard.model.ProjectStatus;
import com.freelance.projectboard.repository.BidRepository;
import com.freelance.projectboard.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Data initializer to populate sample data on application startup
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {
    
    private final ProjectRepository projectRepository;
    private final BidRepository bidRepository;
    
    @Override
    @Transactional
    public void run(String... args) {
        log.info("Initializing sample data...");
        
        // Create sample projects
        Project p1 = Project.builder()
            .title("E-Commerce Website Development")
            .category("Web Development")
            .budget(new BigDecimal("5000.00"))
            .deadline(LocalDate.now().plusDays(30))
            .description("Looking for an experienced developer to build a full-featured e-commerce website with product catalog, shopping cart, payment integration, and admin panel. Technologies preferred: Spring Boot, React, PostgreSQL.")
            .clientEmail("john.doe@example.com")
            .status(ProjectStatus.OPEN)
            .build();
        
        Project p2 = Project.builder()
            .title("Mobile App UI/UX Design")
            .category("Graphic Design")
            .budget(new BigDecimal("2500.00"))
            .deadline(LocalDate.now().plusDays(20))
            .description("Need a creative designer to design modern and user-friendly UI/UX for a fitness tracking mobile application. Should include mockups for all major screens and interactive prototype.")
            .clientEmail("sarah.smith@example.com")
            .status(ProjectStatus.OPEN)
            .build();
        
        Project p3 = Project.builder()
            .title("SEO Optimization for Blog")
            .category("SEO")
            .budget(new BigDecimal("800.00"))
            .deadline(LocalDate.now().plusDays(15))
            .description("Seeking an SEO expert to optimize our technology blog for search engines. Tasks include keyword research, on-page optimization, technical SEO audit, and content recommendations.")
            .clientEmail("mike.johnson@example.com")
            .status(ProjectStatus.OPEN)
            .build();
        
        Project p4 = Project.builder()
            .title("Data Analysis Dashboard")
            .category("Data Science")
            .budget(new BigDecimal("3500.00"))
            .deadline(LocalDate.now().plusDays(45))
            .description("Create an interactive data analysis dashboard using Python, Pandas, and Plotly. The dashboard should visualize sales data with various charts, filters, and KPI metrics.")
            .clientEmail("emily.wilson@example.com")
            .status(ProjectStatus.ASSIGNED)
            .build();
        
        Project p5 = Project.builder()
            .title("Content Writing for Tech Blog")
            .category("Content Writing")
            .budget(new BigDecimal("600.00"))
            .deadline(LocalDate.now().plusDays(10))
            .description("Need 10 high-quality blog posts (800-1000 words each) on various technology topics including AI, cloud computing, and cybersecurity. Must be SEO-optimized and engaging.")
            .clientEmail("david.brown@example.com")
            .status(ProjectStatus.OPEN)
            .build();
        
        Project p6 = Project.builder()
            .title("Video Editing for YouTube Channel")
            .category("Video Editing")
            .budget(new BigDecimal("1200.00"))
            .deadline(LocalDate.now().plusDays(7))
            .description("Looking for a skilled video editor to edit 5 YouTube videos. Need professional cuts, color grading, sound mixing, motion graphics, and thumbnail design.")
            .clientEmail("lisa.anderson@example.com")
            .status(ProjectStatus.CLOSED)
            .build();
        
        Project p7 = Project.builder()
            .title("React Native Mobile App Development")
            .category("Mobile Development")
            .budget(new BigDecimal("8000.00"))
            .deadline(LocalDate.now().plusDays(60))
            .description("Develop a cross-platform mobile app using React Native for both iOS and Android. App should include user authentication, real-time chat, push notifications, and integration with REST API.")
            .clientEmail("robert.taylor@example.com")
            .status(ProjectStatus.OPEN)
            .build();
        
        projectRepository.save(p1);
        projectRepository.save(p2);
        projectRepository.save(p3);
        projectRepository.save(p4);
        projectRepository.save(p5);
        projectRepository.save(p6);
        projectRepository.save(p7);
        
        log.info("Created {} sample projects", 7);
        
        // Create sample bids for some projects
        Bid bid1 = Bid.builder()
            .bidAmount(new BigDecimal("4500.00"))
            .message("I have 8 years of experience in full-stack web development with expertise in Spring Boot and React. I've built 15+ e-commerce platforms with secure payment integration. I can deliver this project within 25 days with clean code and comprehensive testing.")
            .freelancerEmail("alex.developer@freelance.com")
            .project(p1)
            .build();
        
        Bid bid2 = Bid.builder()
            .bidAmount(new BigDecimal("4800.00"))
            .message("As a certified Java developer with React expertise, I can build a scalable e-commerce solution. My portfolio includes similar projects with 99.9% uptime. I offer 3 months of free support post-launch.")
            .freelancerEmail("maria.coder@freelance.com")
            .project(p1)
            .build();
        
        Bid bid3 = Bid.builder()
            .bidAmount(new BigDecimal("4200.00"))
            .message("Hi! I'm a full-stack developer specializing in e-commerce solutions. I can implement all required features including inventory management, order tracking, and analytics dashboard. Previous clients rate me 5/5 stars.")
            .freelancerEmail("james.webdev@freelance.com")
            .project(p1)
            .build();
        
        Bid bid4 = Bid.builder()
            .bidAmount(new BigDecimal("2200.00"))
            .message("I'm a UI/UX designer with 6 years of experience in mobile app design. My designs are user-centric, modern, and follow the latest design trends. I'll provide unlimited revisions until you're 100% satisfied.")
            .freelancerEmail("sophia.designer@freelance.com")
            .project(p2)
            .build();
        
        Bid bid5 = Bid.builder()
            .bidAmount(new BigDecimal("2400.00"))
            .message("Creative designer here! I specialize in fitness app UI/UX and have designed 20+ health & fitness apps. I'll deliver Figma files with interactive prototypes and design system documentation.")
            .freelancerEmail("olivia.creative@freelance.com")
            .project(p2)
            .build();
        
        Bid bid6 = Bid.builder()
            .bidAmount(new BigDecimal("700.00"))
            .message("SEO specialist with proven track record of improving organic traffic by 200%+. I'll conduct comprehensive keyword research, optimize all on-page elements, and provide monthly reports with actionable insights.")
            .freelancerEmail("daniel.seo@freelance.com")
            .project(p3)
            .build();
        
        Bid bid7 = Bid.builder()
            .bidAmount(new BigDecimal("550.00"))
            .message("I'm a content writer specializing in technology topics. I've written 500+ SEO-optimized articles for top tech blogs. Each article will be thoroughly researched, engaging, and optimized for target keywords.")
            .freelancerEmail("emma.writer@freelance.com")
            .project(p5)
            .build();
        
        Bid bid8 = Bid.builder()
            .bidAmount(new BigDecimal("620.00"))
            .message("Tech content writer with computer science background. I can explain complex topics in simple terms. All articles will be plagiarism-free, fact-checked, and include relevant examples and case studies.")
            .freelancerEmail("william.blogger@freelance.com")
            .project(p5)
            .build();
        
        Bid bid9 = Bid.builder()
            .bidAmount(new BigDecimal("7500.00"))
            .message("Senior React Native developer with 10+ apps published on App Store and Play Store. I follow best practices for performance, security, and code maintainability. Can start immediately!")
            .freelancerEmail("christopher.mobile@freelance.com")
            .project(p7)
            .build();
        
        bidRepository.save(bid1);
        bidRepository.save(bid2);
        bidRepository.save(bid3);
        bidRepository.save(bid4);
        bidRepository.save(bid5);
        bidRepository.save(bid6);
        bidRepository.save(bid7);
        bidRepository.save(bid8);
        bidRepository.save(bid9);
        
        log.info("Created {} sample bids", 9);
        log.info("Sample data initialization complete!");
    }
}
