package com.sambo.portfolio.risk.service;

import com.sambo.portfolio.risk.domain.DeploymentAssessment;
import com.sambo.portfolio.risk.domain.RiskLevel;
import com.sambo.portfolio.risk.domain.ServiceTier;
import com.sambo.portfolio.risk.dto.RiskScoreRequest;
import com.sambo.portfolio.risk.dto.RiskScoreResponse;
import com.sambo.portfolio.risk.repository.DeploymentAssessmentRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RiskScoringService {
    private final DeploymentAssessmentRepository repository;

    public RiskScoringService(DeploymentAssessmentRepository repository) {
        this.repository = repository;
    }

    public RiskScoreResponse score(RiskScoreRequest request) {
        int score = 0;
        List<String> recommendations = new ArrayList<>();

        score += tierWeight(request.serviceTier());
        score += changeSizeWeight(request.linesChanged());
        score += testPassRateWeight(request.testPassRate());
        score += request.recentIncidentCount() * 8;

        if (!request.hasRollbackPlan()) {
            score += 20;
            recommendations.add("Add a documented rollback plan before production deployment.");
        }
        if (request.approvalCount() < 2) {
            score += 10;
            recommendations.add("Collect at least two approvals for high-impact services.");
        }
        if (request.testPassRate() < 95) {
            recommendations.add("Improve automated test pass rate before release.");
        }
        if (request.recentIncidentCount() > 0) {
            recommendations.add("Review recent incidents and add mitigation steps to release notes.");
        }

        score = Math.min(100, score);
        RiskLevel level = toRiskLevel(score);
        boolean productionReady = level == RiskLevel.LOW || (level == RiskLevel.MEDIUM && request.hasRollbackPlan());

        DeploymentAssessment saved = repository.save(new DeploymentAssessment(
                request.serviceName(), request.serviceTier(), request.linesChanged(), request.testPassRate(),
                request.recentIncidentCount(), request.hasRollbackPlan(), request.approvalCount(), score, level
        ));

        return new RiskScoreResponse(saved.getId(), saved.getServiceName(), saved.getRiskScore(), saved.getRiskLevel(), productionReady, recommendations);
    }

    private int tierWeight(ServiceTier tier) {
        return switch (tier) {
            case TIER_1 -> 25;
            case TIER_2 -> 15;
            case TIER_3 -> 5;
        };
    }

    private int changeSizeWeight(int linesChanged) {
        if (linesChanged > 2000) return 25;
        if (linesChanged > 500) return 15;
        if (linesChanged > 100) return 8;
        return 2;
    }

    private int testPassRateWeight(double testPassRate) {
        if (testPassRate < 80) return 25;
        if (testPassRate < 90) return 15;
        if (testPassRate < 95) return 8;
        return 0;
    }

    private RiskLevel toRiskLevel(int score) {
        if (score >= 80) return RiskLevel.CRITICAL;
        if (score >= 60) return RiskLevel.HIGH;
        if (score >= 35) return RiskLevel.MEDIUM;
        return RiskLevel.LOW;
    }
}
