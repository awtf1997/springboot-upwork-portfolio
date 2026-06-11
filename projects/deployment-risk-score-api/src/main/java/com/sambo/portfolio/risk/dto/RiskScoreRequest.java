package com.sambo.portfolio.risk.dto;

import com.sambo.portfolio.risk.domain.ServiceTier;
import jakarta.validation.constraints.*;

public record RiskScoreRequest(
        @NotBlank @Size(max = 120) String serviceName,
        @NotNull ServiceTier serviceTier,
        @Min(0) int linesChanged,
        @DecimalMin("0.0") @DecimalMax("100.0") double testPassRate,
        @Min(0) int recentIncidentCount,
        boolean hasRollbackPlan,
        @Min(0) int approvalCount
) {}
