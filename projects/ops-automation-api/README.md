# Operations Automation API

A Spring Boot backend for asynchronous operations automation. It accepts job requests, runs background processing, tracks status, and returns structured results.

## Client problem solved

Teams often have manual operational work such as report generation, bulk checks, validation jobs, CSV processing, or internal workflow automation. This project shows how I structure a backend API for those jobs.

## Features

- Submit automation jobs
- Async processing using Spring `@Async`
- Job status tracking
- Result summary
- H2 persistence
- Clean REST endpoints
- Test coverage for job lifecycle

## Run locally

```bash
mvn spring-boot:run
```

Base URL:

```text
http://localhost:8083
```

## Sample curl

```bash
curl -X POST http://localhost:8083/api/jobs \
  -H "Content-Type: application/json" \
  -d '{
    "jobType":"CSV_VALIDATION",
    "submittedBy":"ops-user",
    "payload":"id,name,amount\n1,Alpha,100\n2,Beta,250"
  }'
```

```bash
curl http://localhost:8083/api/jobs/1
```

## Tech stack

Java 21, Spring Boot, Spring Async, Spring Data JPA, H2, JUnit.
