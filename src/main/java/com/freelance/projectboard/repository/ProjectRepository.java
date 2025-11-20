package com.freelance.projectboard.repository;

import com.freelance.projectboard.model.Project;
import com.freelance.projectboard.model.ProjectStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository for Project entity with custom query methods
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    
    // Find by status
    List<Project> findByStatus(ProjectStatus status);
    
    // Find by category
    List<Project> findByCategory(String category);
    
    // Find by category and status
    List<Project> findByCategoryAndStatus(String category, ProjectStatus status);
    
    // Find by budget range
    List<Project> findByBudgetBetween(BigDecimal minBudget, BigDecimal maxBudget);
    
    // Find by budget range and status
    List<Project> findByBudgetBetweenAndStatus(BigDecimal minBudget, BigDecimal maxBudget, ProjectStatus status);
    
    // Find by category and budget range
    List<Project> findByCategoryAndBudgetBetween(String category, BigDecimal minBudget, BigDecimal maxBudget);
    
    // Complex filter query - category, status, and budget range
    @Query("SELECT p FROM Project p WHERE " +
           "(:category IS NULL OR p.category = :category) AND " +
           "(:status IS NULL OR p.status = :status) AND " +
           "(:minBudget IS NULL OR p.budget >= :minBudget) AND " +
           "(:maxBudget IS NULL OR p.budget <= :maxBudget)")
    List<Project> findByFilters(
        @Param("category") String category,
        @Param("status") ProjectStatus status,
        @Param("minBudget") BigDecimal minBudget,
        @Param("maxBudget") BigDecimal maxBudget
    );
    
    // Find projects with no bids
    @Query("SELECT p FROM Project p WHERE SIZE(p.bids) = 0")
    List<Project> findProjectsWithNoBids();
    
    // Find projects with bid count less than or equal to N
    @Query("SELECT p FROM Project p WHERE SIZE(p.bids) <= :maxBids")
    List<Project> findProjectsWithBidsLessThanOrEqual(@Param("maxBids") int maxBids);
    
    // Get all distinct categories
    @Query("SELECT DISTINCT p.category FROM Project p ORDER BY p.category")
    List<String> findAllDistinctCategories();
}
