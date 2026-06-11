package com.sambo.portfolio.ops.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "automation_jobs")
public class AutomationJob {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String jobType;

    @Column(nullable = false)
    private String submittedBy;

    @Lob
    private String payload;

    @Enumerated(EnumType.STRING)
    private JobStatus status = JobStatus.SUBMITTED;

    @Lob
    private String resultSummary;

    private Instant submittedAt = Instant.now();
    private Instant completedAt;

    protected AutomationJob() {
    }

    public AutomationJob(String jobType, String submittedBy, String payload) {
        this.jobType = jobType;
        this.submittedBy = submittedBy;
        this.payload = payload;
    }

    public Long getId() { return id; }
    public String getJobType() { return jobType; }
    public String getSubmittedBy() { return submittedBy; }
    public String getPayload() { return payload; }
    public JobStatus getStatus() { return status; }
    public String getResultSummary() { return resultSummary; }
    public Instant getSubmittedAt() { return submittedAt; }
    public Instant getCompletedAt() { return completedAt; }

    public void markRunning() {
        this.status = JobStatus.RUNNING;
    }

    public void markCompleted(String resultSummary) {
        this.status = JobStatus.COMPLETED;
        this.resultSummary = resultSummary;
        this.completedAt = Instant.now();
    }

    public void markFailed(String reason) {
        this.status = JobStatus.FAILED;
        this.resultSummary = reason;
        this.completedAt = Instant.now();
    }
}
