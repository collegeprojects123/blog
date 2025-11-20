package com.freelance.projectboard.controller;

import com.freelance.projectboard.model.Project;
import com.freelance.projectboard.model.ProjectStatus;
import com.freelance.projectboard.service.BidService;
import com.freelance.projectboard.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * MVC Controller for Project management
 */
@Controller
@RequestMapping("/projects")
@RequiredArgsConstructor
@Slf4j
public class ProjectController {
    
    private final ProjectService projectService;
    private final BidService bidService;
    
    /**
     * List all projects with optional filters
     */
    @GetMapping
    public String listProjects(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) ProjectStatus status,
            @RequestParam(required = false) BigDecimal minBudget,
            @RequestParam(required = false) BigDecimal maxBudget,
            @RequestParam(required = false) Integer maxBids,
            @RequestParam(required = false, defaultValue = "false") boolean noBidsOnly,
            Model model) {
        
        log.info("Listing projects - Category: {}, Status: {}, MinBudget: {}, MaxBudget: {}, MaxBids: {}, NoBidsOnly: {}",
                 category, status, minBudget, maxBudget, maxBids, noBidsOnly);
        
        List<Project> projects;
        
        // Apply filters
        if (noBidsOnly) {
            projects = projectService.getProjectsWithNoBids();
        } else if (maxBids != null) {
            projects = projectService.getProjectsWithBidsLessThanOrEqual(maxBids);
        } else if (category != null || status != null || minBudget != null || maxBudget != null) {
            projects = projectService.filterProjects(category, status, minBudget, maxBudget);
        } else {
            projects = projectService.getAllProjects();
        }
        
        // Create a map to store minimum bids for each project
        Map<Long, BigDecimal> minBidMap = new HashMap<>();
        for (Project project : projects) {
            bidService.getMinimumBidForProject(project.getId())
                .ifPresent(minBid -> minBidMap.put(project.getId(), minBid));
        }
        
        // Add bid statistics to model for each project
        model.addAttribute("projects", projects);
        model.addAttribute("minBidMap", minBidMap);
        model.addAttribute("categories", projectService.getAllCategories());
        model.addAttribute("statuses", ProjectStatus.values());
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("minBudget", minBudget);
        model.addAttribute("maxBudget", maxBudget);
        model.addAttribute("maxBids", maxBids);
        model.addAttribute("noBidsOnly", noBidsOnly);
        
        return "projects/list";
    }
    
    /**
     * Show project details
     */
    @GetMapping("/{id}")
    public String viewProject(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        log.info("Viewing project with id: {}", id);
        
        return projectService.getProjectById(id)
            .map(project -> {
                model.addAttribute("project", project);
                model.addAttribute("bids", bidService.getBidsForProject(id));
                model.addAttribute("bidCount", bidService.getBidCountForProject(id));
                model.addAttribute("minimumBid", bidService.getMinimumBidForProject(id).orElse(null));
                return "projects/detail";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("error", "Project not found");
                return "redirect:/projects";
            });
    }
    
    /**
     * Show form to create new project
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        log.info("Showing create project form");
        model.addAttribute("project", new Project());
        model.addAttribute("categories", projectService.getAllCategories());
        return "projects/form";
    }
    
    /**
     * Create a new project
     */
    @PostMapping
    public String createProject(@Valid @ModelAttribute Project project, 
                               BindingResult result, 
                               Model model,
                               RedirectAttributes redirectAttributes) {
        log.info("Creating new project: {}", project.getTitle());
        
        if (result.hasErrors()) {
            model.addAttribute("categories", projectService.getAllCategories());
            return "projects/form";
        }
        
        try {
            Project savedProject = projectService.createProject(project);
            redirectAttributes.addFlashAttribute("success", "Project created successfully!");
            return "redirect:/projects/" + savedProject.getId();
        } catch (Exception e) {
            log.error("Error creating project", e);
            model.addAttribute("error", "Error creating project: " + e.getMessage());
            model.addAttribute("categories", projectService.getAllCategories());
            return "projects/form";
        }
    }
    
    /**
     * Show form to edit project
     */
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        log.info("Showing edit form for project id: {}", id);
        
        return projectService.getProjectById(id)
            .map(project -> {
                model.addAttribute("project", project);
                model.addAttribute("categories", projectService.getAllCategories());
                return "projects/form";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("error", "Project not found");
                return "redirect:/projects";
            });
    }
    
    /**
     * Update an existing project
     */
    @PostMapping("/{id}")
    public String updateProject(@PathVariable Long id,
                               @Valid @ModelAttribute Project project,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        log.info("Updating project id: {}", id);
        
        if (result.hasErrors()) {
            project.setId(id);
            model.addAttribute("categories", projectService.getAllCategories());
            return "projects/form";
        }
        
        try {
            projectService.updateProject(id, project);
            redirectAttributes.addFlashAttribute("success", "Project updated successfully!");
            return "redirect:/projects/" + id;
        } catch (Exception e) {
            log.error("Error updating project", e);
            model.addAttribute("error", "Error updating project: " + e.getMessage());
            model.addAttribute("categories", projectService.getAllCategories());
            return "projects/form";
        }
    }
    
    /**
     * Update project status
     */
    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id,
                              @RequestParam ProjectStatus status,
                              RedirectAttributes redirectAttributes) {
        log.info("Updating status for project id: {} to {}", id, status);
        
        try {
            projectService.updateProjectStatus(id, status);
            redirectAttributes.addFlashAttribute("success", "Project status updated to " + status);
        } catch (Exception e) {
            log.error("Error updating project status", e);
            redirectAttributes.addFlashAttribute("error", "Error updating status: " + e.getMessage());
        }
        
        return "redirect:/projects/" + id;
    }
    
    /**
     * Delete a project
     */
    @PostMapping("/{id}/delete")
    public String deleteProject(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        log.info("Deleting project id: {}", id);
        
        try {
            projectService.deleteProject(id);
            redirectAttributes.addFlashAttribute("success", "Project deleted successfully!");
        } catch (Exception e) {
            log.error("Error deleting project", e);
            redirectAttributes.addFlashAttribute("error", "Error deleting project: " + e.getMessage());
        }
        
        return "redirect:/projects";
    }
}
