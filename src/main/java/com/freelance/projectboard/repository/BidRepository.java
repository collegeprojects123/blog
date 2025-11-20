package com.freelance.projectboard.repository;

import com.freelance.projectboard.model.Bid;
import com.freelance.projectboard.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repository for Bid entity
 */
@Repository
public interface BidRepository extends JpaRepository<Bid, Long> {
    
    // Find all bids for a project
    List<Bid> findByProjectOrderByBidAmountAsc(Project project);
    
    // Find all bids for a project by project ID
    List<Bid> findByProjectIdOrderByBidAmountAsc(Long projectId);
    
    // Count bids for a project
    long countByProject(Project project);
    
    // Count bids for a project by project ID
    long countByProjectId(Long projectId);
    
    // Find minimum bid for a project
    @Query("SELECT MIN(b.bidAmount) FROM Bid b WHERE b.project = :project")
    Optional<BigDecimal> findMinBidAmountByProject(@Param("project") Project project);
    
    // Find minimum bid for a project by ID
    @Query("SELECT MIN(b.bidAmount) FROM Bid b WHERE b.project.id = :projectId")
    Optional<BigDecimal> findMinBidAmountByProjectId(@Param("projectId") Long projectId);
    
    // Check if freelancer has already bid on a project
    boolean existsByProjectAndFreelancerEmail(Project project, String freelancerEmail);
    
    // Check if freelancer has already bid on a project by project ID
    boolean existsByProjectIdAndFreelancerEmail(Long projectId, String freelancerEmail);
    
    // Find bid by project and freelancer email
    Optional<Bid> findByProjectAndFreelancerEmail(Project project, String freelancerEmail);
}
