package com.freelance.projectboard.service;

import com.freelance.projectboard.model.Bid;
import com.freelance.projectboard.model.Project;
import com.freelance.projectboard.model.ProjectStatus;
import com.freelance.projectboard.repository.BidRepository;
import com.freelance.projectboard.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Service layer for Bid management
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class BidService {
    
    private final BidRepository bidRepository;
    private final ProjectRepository projectRepository;
    
    /**
     * Submit a bid for a project
     */
    public Bid submitBid(Long projectId, Bid bid) {
        log.debug("Submitting bid for project id: {}", projectId);
        
        // Find the project
        Project project = projectRepository.findById(projectId)
            .orElseThrow(() -> new RuntimeException("Project not found with id: " + projectId));
        
        // Check if project accepts bids (status must be OPEN)
        if (project.getStatus() != ProjectStatus.OPEN) {
            throw new RuntimeException("Cannot submit bid. Project status is " + project.getStatus() + 
                                     ". Only OPEN projects accept bids.");
        }
        
        // Check if freelancer has already submitted a bid for this project
        if (bidRepository.existsByProjectIdAndFreelancerEmail(projectId, bid.getFreelancerEmail())) {
            throw new RuntimeException("You have already submitted a bid for this project. Only one bid per freelancer is allowed.");
        }
        
        // Validate bid amount against project budget
        if (bid.getBidAmount().compareTo(project.getBudget()) > 0) {
            log.warn("Bid amount {} exceeds project budget {}", bid.getBidAmount(), project.getBudget());
        }
        
        // Associate bid with project
        bid.setProject(project);
        
        // Save the bid
        Bid savedBid = bidRepository.save(bid);
        log.info("Bid submitted successfully for project {} by {}", projectId, bid.getFreelancerEmail());
        
        return savedBid;
    }
    
    /**
     * Get all bids for a project
     */
    public List<Bid> getBidsForProject(Long projectId) {
        log.debug("Fetching bids for project id: {}", projectId);
        return bidRepository.findByProjectIdOrderByBidAmountAsc(projectId);
    }
    
    /**
     * Get bid count for a project
     */
    public long getBidCountForProject(Long projectId) {
        log.debug("Counting bids for project id: {}", projectId);
        return bidRepository.countByProjectId(projectId);
    }
    
    /**
     * Get minimum bid amount for a project
     */
    public Optional<BigDecimal> getMinimumBidForProject(Long projectId) {
        log.debug("Finding minimum bid for project id: {}", projectId);
        return bidRepository.findMinBidAmountByProjectId(projectId);
    }
    
    /**
     * Check if a freelancer has already bid on a project
     */
    public boolean hasFreelancerBid(Long projectId, String freelancerEmail) {
        return bidRepository.existsByProjectIdAndFreelancerEmail(projectId, freelancerEmail);
    }
    
    /**
     * Get a specific bid by ID
     */
    public Optional<Bid> getBidById(Long bidId) {
        log.debug("Fetching bid with id: {}", bidId);
        return bidRepository.findById(bidId);
    }
    
    /**
     * Delete a bid
     */
    public void deleteBid(Long bidId) {
        log.debug("Deleting bid with id: {}", bidId);
        
        if (!bidRepository.existsById(bidId)) {
            throw new RuntimeException("Bid not found with id: " + bidId);
        }
        
        bidRepository.deleteById(bidId);
    }
    
    /**
     * Get all bids
     */
    public List<Bid> getAllBids() {
        log.debug("Fetching all bids");
        return bidRepository.findAll();
    }
}
