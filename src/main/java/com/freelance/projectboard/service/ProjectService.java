package com.freelance.projectboard.service;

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
 * Service layer for Project management
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ProjectService {
    
    private final ProjectRepository projectRepository;
    private final BidRepository bidRepository;
    
    /**
     * Get all projects
     */
    public List<Project> getAllProjects() {
        log.debug("Fetching all projects");
        return projectRepository.findAll();
    }
    
    /**
     * Get project by ID
     */
    public Optional<Project> getProjectById(Long id) {
        log.debug("Fetching project with id: {}", id);
        return projectRepository.findById(id);
    }
    
    /**
     * Create a new project
     */
    public Project createProject(Project project) {
        log.debug("Creating new project: {}", project.getTitle());
        project.setStatus(ProjectStatus.OPEN);
        return projectRepository.save(project);
    }
    
    /**
     * Update an existing project
     */
    public Project updateProject(Long id, Project projectDetails) {
        log.debug("Updating project with id: {}", id);
        
        Project project = projectRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
        
        project.setTitle(projectDetails.getTitle());
        project.setCategory(projectDetails.getCategory());
        project.setBudget(projectDetails.getBudget());
        project.setDeadline(projectDetails.getDeadline());
        project.setDescription(projectDetails.getDescription());
        project.setClientEmail(projectDetails.getClientEmail());
        
        return projectRepository.save(project);
    }
    
    /**
     * Update project status
     */
    public Project updateProjectStatus(Long id, ProjectStatus status) {
        log.debug("Updating project status for id: {} to {}", id, status);
        
        Project project = projectRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Project not found with id: " + id));
        
        project.setStatus(status);
        return projectRepository.save(project);
    }
    
    /**
     * Delete a project
     */
    public void deleteProject(Long id) {
        log.debug("Deleting project with id: {}", id);
        
        if (!projectRepository.existsById(id)) {
            throw new RuntimeException("Project not found with id: " + id);
        }
        
        projectRepository.deleteById(id);
    }
    
    /**
     * Filter projects by various criteria
     */
    public List<Project> filterProjects(String category, ProjectStatus status, 
                                       BigDecimal minBudget, BigDecimal maxBudget) {
        log.debug("Filtering projects - Category: {}, Status: {}, MinBudget: {}, MaxBudget: {}", 
                  category, status, minBudget, maxBudget);
        
        return projectRepository.findByFilters(category, status, minBudget, maxBudget);
    }
    
    /**
     * Get projects by status
     */
    public List<Project> getProjectsByStatus(ProjectStatus status) {
        log.debug("Fetching projects with status: {}", status);
        return projectRepository.findByStatus(status);
    }
    
    /**
     * Get projects by category
     */
    public List<Project> getProjectsByCategory(String category) {
        log.debug("Fetching projects in category: {}", category);
        return projectRepository.findByCategory(category);
    }
    
    /**
     * Get projects with no bids
     */
    public List<Project> getProjectsWithNoBids() {
        log.debug("Fetching projects with no bids");
        return projectRepository.findProjectsWithNoBids();
    }
    
    /**
     * Get projects with bid count less than or equal to N
     */
    public List<Project> getProjectsWithBidsLessThanOrEqual(int maxBids) {
        log.debug("Fetching projects with bids <= {}", maxBids);
        return projectRepository.findProjectsWithBidsLessThanOrEqual(maxBids);
    }
    
    /**
     * Get all distinct categories
     */
    public List<String> getAllCategories() {
        log.debug("Fetching all distinct categories");
        return projectRepository.findAllDistinctCategories();
    }
    
    /**
     * Get bid count for a project
     */
    public long getBidCount(Long projectId) {
        return bidRepository.countByProjectId(projectId);
    }
    
    /**
     * Get minimum bid for a project
     */
    public Optional<BigDecimal> getMinimumBid(Long projectId) {
        return bidRepository.findMinBidAmountByProjectId(projectId);
    }
}
