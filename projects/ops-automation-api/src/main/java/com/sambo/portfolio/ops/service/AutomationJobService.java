package com.sambo.portfolio.ops.service;

import com.sambo.portfolio.ops.domain.AutomationJob;
import com.sambo.portfolio.ops.dto.CreateJobRequest;
import com.sambo.portfolio.ops.dto.JobResponse;
import com.sambo.portfolio.ops.exception.ResourceNotFoundException;
import com.sambo.portfolio.ops.repository.AutomationJobRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AutomationJobService {
    private final AutomationJobRepository repository;

    public AutomationJobService(AutomationJobRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public JobResponse submit(CreateJobRequest request) {
        AutomationJob job = repository.save(new AutomationJob(request.jobType(), request.submittedBy(), request.payload()));
        processAsync(job.getId());
        return toResponse(job);
    }

    @Transactional(readOnly = true)
    public JobResponse get(Long jobId) {
        return repository.findById(jobId).map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("job not found: " + jobId));
    }

    @Transactional(readOnly = true)
    public List<JobResponse> list() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Async
    @Transactional
    public void processAsync(Long jobId) {
        AutomationJob job = repository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("job not found: " + jobId));
        try {
            job.markRunning();
            repository.save(job);

            String[] lines = job.getPayload().split("\\R");
            int lineCount = lines.length;
            int nonEmptyLines = 0;
            for (String line : lines) {
                if (!line.isBlank()) {
                    nonEmptyLines++;
                }
            }
            String summary = "Processed jobType=%s; totalLines=%d; nonEmptyLines=%d; payloadCharacters=%d"
                    .formatted(job.getJobType(), lineCount, nonEmptyLines, job.getPayload().length());
            job.markCompleted(summary);
        } catch (Exception ex) {
            job.markFailed("Processing failed: " + ex.getMessage());
        }
        repository.save(job);
    }

    private JobResponse toResponse(AutomationJob job) {
        return new JobResponse(job.getId(), job.getJobType(), job.getSubmittedBy(), job.getStatus(),
                job.getResultSummary(), job.getSubmittedAt(), job.getCompletedAt());
    }
}
