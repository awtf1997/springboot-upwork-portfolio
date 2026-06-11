package com.sambo.portfolio.ops.repository;

import com.sambo.portfolio.ops.domain.AutomationJob;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutomationJobRepository extends JpaRepository<AutomationJob, Long> {
}
