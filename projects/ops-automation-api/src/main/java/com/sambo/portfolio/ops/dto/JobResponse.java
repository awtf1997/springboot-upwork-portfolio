package com.sambo.portfolio.ops.dto;

import com.sambo.portfolio.ops.domain.JobStatus;
import java.time.Instant;

public record JobResponse(
        Long id,
        String jobType,
        String submittedBy,
        JobStatus status,
        String resultSummary,
        Instant submittedAt,
        Instant completedAt
) {}
