package com.sambo.portfolio.ops;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class OpsAutomationApplication {
    public static void main(String[] args) {
        SpringApplication.run(OpsAutomationApplication.class, args);
    }
}
