package com.freelance.projectboard.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entity representing a Freelance Project
 */
@Entity
@Table(name = "projects")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Project {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Title is required")
    @Size(min = 3, max = 200, message = "Title must be between 3 and 200 characters")
    @Column(nullable = false)
    private String title;
    
    @NotBlank(message = "Category is required")
    @Size(max = 100, message = "Category must not exceed 100 characters")
    @Column(nullable = false)
    private String category;
    
    @NotNull(message = "Budget is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Budget must be greater than 0")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal budget;
    
    @NotNull(message = "Deadline is required")
    @Future(message = "Deadline must be a future date")
    @Column(nullable = false)
    private LocalDate deadline;
    
    @NotBlank(message = "Description is required")
    @Size(min = 10, max = 2000, message = "Description must be between 10 and 2000 characters")
    @Column(nullable = false, length = 2000)
    private String description;
    
    @NotBlank(message = "Client email is required")
    @Email(message = "Please provide a valid email address")
    @Column(nullable = false)
    private String clientEmail;
    
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime postedOn;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private ProjectStatus status = ProjectStatus.OPEN;
    
    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    @ToString.Exclude
    private List<Bid> bids = new ArrayList<>();
    
    // Helper method to add a bid
    public void addBid(Bid bid) {
        bids.add(bid);
        bid.setProject(this);
    }
    
    // Helper method to remove a bid
    public void removeBid(Bid bid) {
        bids.remove(bid);
        bid.setProject(null);
    }
    
    // Check if project accepts bids
    public boolean acceptsBids() {
        return status == ProjectStatus.OPEN;
    }
    
    // Get bid count
    public int getBidCount() {
        return bids.size();
    }
}
