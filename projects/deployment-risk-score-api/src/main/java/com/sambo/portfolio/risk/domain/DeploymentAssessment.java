package com.sambo.portfolio.risk.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "deployment_assessments")
public class DeploymentAssessment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String serviceName;

    @Enumerated(EnumType.STRING)
    private ServiceTier serviceTier;

    private int linesChanged;
    private double testPassRate;
    private int recentIncidentCount;
    private boolean rollbackPlanAvailable;
    private int approvalCount;
    private int riskScore;

    @Enumerated(EnumType.STRING)
    private RiskLevel riskLevel;

    private Instant createdAt = Instant.now();

    protected DeploymentAssessment() {
    }

    public DeploymentAssessment(String serviceName, ServiceTier serviceTier, int linesChanged, double testPassRate,
                                int recentIncidentCount, boolean rollbackPlanAvailable, int approvalCount,
                                int riskScore, RiskLevel riskLevel) {
        this.serviceName = serviceName;
        this.serviceTier = serviceTier;
        this.linesChanged = linesChanged;
        this.testPassRate = testPassRate;
        this.recentIncidentCount = recentIncidentCount;
        this.rollbackPlanAvailable = rollbackPlanAvailable;
        this.approvalCount = approvalCount;
        this.riskScore = riskScore;
        this.riskLevel = riskLevel;
    }

    public Long getId() { return id; }
    public String getServiceName() { return serviceName; }
    public ServiceTier getServiceTier() { return serviceTier; }
    public int getLinesChanged() { return linesChanged; }
    public double getTestPassRate() { return testPassRate; }
    public int getRecentIncidentCount() { return recentIncidentCount; }
    public boolean isRollbackPlanAvailable() { return rollbackPlanAvailable; }
    public int getApprovalCount() { return approvalCount; }
    public int getRiskScore() { return riskScore; }
    public RiskLevel getRiskLevel() { return riskLevel; }
    public Instant getCreatedAt() { return createdAt; }
}
