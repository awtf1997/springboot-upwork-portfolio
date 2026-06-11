# Spring Boot Upwork Portfolio — Sambo Dey Podder

This repository is a curated backend engineering portfolio built for Upwork clients. It demonstrates production-style Spring Boot work across fintech APIs, cloud deployment reliability, and operations automation.

## Why these projects?

They are aligned with my professional background in backend/cloud systems, Java Spring microservices, Azure, CI/CD, production support, testing, and automation.

## Projects

| Project | What it proves | Stack |
|---|---|---|
| [`secure-transaction-ledger-api`](projects/secure-transaction-ledger-api) | Secure REST APIs, fintech-style transactions, validation, persistence, testing | Java 21, Spring Boot, Spring Security, JPA, H2 |
| [`deployment-risk-score-api`](projects/deployment-risk-score-api) | Cloud deployment risk scoring, business rules, clean service layer, API documentation | Java 21, Spring Boot, JPA, H2 |
| [`ops-automation-api`](projects/ops-automation-api) | Backend automation, async jobs, operational workflows, status tracking | Java 21, Spring Boot, Async, JPA, H2 |

## Portfolio highlights

- Clean REST API design
- DTO/request-response separation
- Validation and error handling
- Layered architecture: controller → service → repository
- H2 database for fast local demo
- Dockerfiles for each project
- GitHub Actions CI workflow
- Upwork-ready project descriptions

## Local setup

Each project can be run independently:

```bash
cd projects/secure-transaction-ledger-api
mvn spring-boot:run
```

Then open:

```text
http://localhost:8081/actuator/health
```

## Recommended GitHub pinned repos

Pin these 3 repositories after publishing:

1. `secure-transaction-ledger-api`
2. `deployment-risk-score-api`
3. `ops-automation-api`

If publishing as one monorepo, pin this repo as:

```text
springboot-upwork-portfolio
```

## Upwork positioning

> I build reliable Java Spring Boot backends, REST APIs, microservices, automation tools, and cloud-ready services for startups and businesses.
