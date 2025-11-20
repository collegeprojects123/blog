package com.freelance.projectboard.controller;

import com.freelance.projectboard.model.Bid;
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

/**
 * MVC Controller for Bid management
 */
@Controller
@RequestMapping("/bids")
@RequiredArgsConstructor
@Slf4j
public class BidController {
    
    private final BidService bidService;
    private final ProjectService projectService;
    
    /**
     * Show form to submit a bid for a project
     */
    @GetMapping("/new")
    public String showBidForm(@RequestParam Long projectId, Model model, RedirectAttributes redirectAttributes) {
        log.info("Showing bid form for project id: {}", projectId);
        
        return projectService.getProjectById(projectId)
            .map(project -> {
                if (!project.acceptsBids()) {
                    redirectAttributes.addFlashAttribute("error", 
                        "This project is " + project.getStatus() + " and does not accept new bids.");
                    return "redirect:/projects/" + projectId;
                }
                
                model.addAttribute("project", project);
                model.addAttribute("bid", new Bid());
                return "bids/form";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("error", "Project not found");
                return "redirect:/projects";
            });
    }
    
    /**
     * Submit a bid for a project
     */
    @PostMapping
    public String submitBid(@RequestParam Long projectId,
                           @Valid @ModelAttribute Bid bid,
                           BindingResult result,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        log.info("Submitting bid for project id: {} by {}", projectId, bid.getFreelancerEmail());
        
        if (result.hasErrors()) {
            return projectService.getProjectById(projectId)
                .map(project -> {
                    model.addAttribute("project", project);
                    return "bids/form";
                })
                .orElse("redirect:/projects");
        }
        
        try {
            bidService.submitBid(projectId, bid);
            redirectAttributes.addFlashAttribute("success", "Bid submitted successfully!");
            return "redirect:/projects/" + projectId;
        } catch (Exception e) {
            log.error("Error submitting bid", e);
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/projects/" + projectId;
        }
    }
    
    /**
     * View all bids for a project
     */
    @GetMapping("/project/{projectId}")
    public String viewProjectBids(@PathVariable Long projectId, Model model, RedirectAttributes redirectAttributes) {
        log.info("Viewing bids for project id: {}", projectId);
        
        return projectService.getProjectById(projectId)
            .map(project -> {
                model.addAttribute("project", project);
                model.addAttribute("bids", bidService.getBidsForProject(projectId));
                return "bids/list";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("error", "Project not found");
                return "redirect:/projects";
            });
    }
    
    /**
     * Delete a bid (admin function)
     */
    @PostMapping("/{id}/delete")
    public String deleteBid(@PathVariable Long id,
                           @RequestParam Long projectId,
                           RedirectAttributes redirectAttributes) {
        log.info("Deleting bid id: {}", id);
        
        try {
            bidService.deleteBid(id);
            redirectAttributes.addFlashAttribute("success", "Bid deleted successfully!");
        } catch (Exception e) {
            log.error("Error deleting bid", e);
            redirectAttributes.addFlashAttribute("error", "Error deleting bid: " + e.getMessage());
        }
        
        return "redirect:/projects/" + projectId;
    }
}
