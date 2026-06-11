package com.sambo.portfolio.ops;

import com.sambo.portfolio.ops.domain.JobStatus;
import com.sambo.portfolio.ops.dto.CreateJobRequest;
import com.sambo.portfolio.ops.service.AutomationJobService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class AutomationJobServiceTest {
    @Autowired
    AutomationJobService jobService;

    @Test
    void submitCreatesJob() {
        var response = jobService.submit(new CreateJobRequest("CSV_VALIDATION", "test-user", "a,b\n1,2"));
        assertThat(response.id()).isNotNull();
        assertThat(response.status()).isIn(JobStatus.SUBMITTED, JobStatus.RUNNING, JobStatus.COMPLETED);
    }
}
