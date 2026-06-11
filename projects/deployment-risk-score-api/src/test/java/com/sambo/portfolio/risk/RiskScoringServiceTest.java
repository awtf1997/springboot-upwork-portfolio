package com.sambo.portfolio.risk;

import com.sambo.portfolio.risk.domain.RiskLevel;
import com.sambo.portfolio.risk.domain.ServiceTier;
import com.sambo.portfolio.risk.dto.RiskScoreRequest;
import com.sambo.portfolio.risk.service.RiskScoringService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class RiskScoringServiceTest {
    @Autowired
    RiskScoringService riskScoringService;

    @Test
    void highRiskDeploymentGetsHighOrCriticalLevel() {
        var response = riskScoringService.score(new RiskScoreRequest(
                "payment-service", ServiceTier.TIER_1, 2500, 82.0, 2, false, 1
        ));

        assertThat(response.riskLevel()).isIn(RiskLevel.HIGH, RiskLevel.CRITICAL);
        assertThat(response.productionReady()).isFalse();
        assertThat(response.recommendations()).isNotEmpty();
    }
}
