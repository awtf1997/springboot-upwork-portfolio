package com.sambo.portfolio.ops.controller;

import com.sambo.portfolio.ops.dto.CreateJobRequest;
import com.sambo.portfolio.ops.dto.JobResponse;
import com.sambo.portfolio.ops.service.AutomationJobService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class AutomationJobController {
    private final AutomationJobService jobService;

    public AutomationJobController(AutomationJobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public JobResponse submit(@Valid @RequestBody CreateJobRequest request) {
        return jobService.submit(request);
    }

    @GetMapping("/{jobId}")
    public JobResponse get(@PathVariable Long jobId) {
        return jobService.get(jobId);
    }

    @GetMapping
    public List<JobResponse> list() {
        return jobService.list();
    }
}
