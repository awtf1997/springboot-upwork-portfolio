package com.sambo.portfolio.risk.controller;

import com.sambo.portfolio.risk.dto.RiskScoreRequest;
import com.sambo.portfolio.risk.dto.RiskScoreResponse;
import com.sambo.portfolio.risk.service.RiskScoringService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/risk-score")
public class RiskScoreController {
    private final RiskScoringService riskScoringService;

    public RiskScoreController(RiskScoringService riskScoringService) {
        this.riskScoringService = riskScoringService;
    }

    @PostMapping
    public RiskScoreResponse score(@Valid @RequestBody RiskScoreRequest request) {
        return riskScoringService.score(request);
    }
}
