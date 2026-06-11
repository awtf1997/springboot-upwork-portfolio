package com.sambo.portfolio.ops.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateJobRequest(
        @NotBlank @Size(max = 80) String jobType,
        @NotBlank @Size(max = 120) String submittedBy,
        @NotBlank String payload
) {}
