package com.sambo.portfolio.risk.repository;

import com.sambo.portfolio.risk.domain.DeploymentAssessment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeploymentAssessmentRepository extends JpaRepository<DeploymentAssessment, Long> {
}
