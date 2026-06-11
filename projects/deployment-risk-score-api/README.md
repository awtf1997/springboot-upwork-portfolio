# Deployment Risk Score API

A Spring Boot service that calculates cloud deployment risk using transparent business rules. This project is inspired by common deployment reliability workflows and does not include any confidential company logic.

## Client problem solved

Engineering teams often need a simple deployment gate that estimates release risk before production. This API can be used as a lightweight internal tool for CI/CD dashboards, release reviews, or change management workflows.

## Risk factors

- Service tier
- Change size
- Test pass rate
- Recent incident count
- Rollback plan availability
- Approval count

## Run locally

```bash
mvn spring-boot:run
```

Base URL:

```text
http://localhost:8082
```

## Sample curl

```bash
curl -X POST http://localhost:8082/api/risk-score \
  -H "Content-Type: application/json" \
  -d '{
    "serviceName":"payment-service",
    "serviceTier":"TIER_1",
    "linesChanged":1200,
    "testPassRate":91.5,
    "recentIncidentCount":2,
    "hasRollbackPlan":true,
    "approvalCount":2
  }'
```

## Tech stack

Java 21, Spring Boot, REST API, Validation, JPA, H2, JUnit.
