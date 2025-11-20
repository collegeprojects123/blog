package com.freelance.projectboard.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO for Project statistics including bid information
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectWithBidStats {
    private Long projectId;
    private String title;
    private String category;
    private BigDecimal budget;
    private String status;
    private int bidCount;
    private BigDecimal minimumBid;
}
