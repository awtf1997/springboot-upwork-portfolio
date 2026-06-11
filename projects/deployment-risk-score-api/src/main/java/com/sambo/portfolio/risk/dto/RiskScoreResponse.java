package com.sambo.portfolio.risk.dto;

import com.sambo.portfolio.risk.domain.RiskLevel;
import java.util.List;

public record RiskScoreResponse(
        Long assessmentId,
        String serviceName,
        int riskScore,
        RiskLevel riskLevel,
        boolean productionReady,
        List<String> recommendations
) {}
