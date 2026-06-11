# Secure Transaction Ledger API

A fintech-style Spring Boot backend that demonstrates secure API design, account creation, deposits, withdrawals, transfers, transaction history, validation, error handling, and automated testing.

## Client problem solved

Small fintech, SaaS, or internal finance teams often need reliable APIs to manage balances and transaction history. This project shows how I structure a clean backend that can be extended into a real product.

## Features

- Create customer accounts
- Deposit and withdraw funds
- Transfer funds between accounts
- List account transactions
- Basic HTTP authentication
- Validation and meaningful API errors
- H2 in-memory database for local demo
- Layered architecture
- Unit/integration tests

## Run locally

```bash
mvn spring-boot:run
```

Base URL:

```text
http://localhost:8081
```

Credentials:

```text
Username: demo
Password: demo123
```

## Sample curl

```bash
curl -u demo:demo123 -X POST http://localhost:8081/api/accounts \
  -H "Content-Type: application/json" \
  -d '{"customerName":"Acme Traders","currency":"INR"}'
```

```bash
curl -u demo:demo123 -X POST http://localhost:8081/api/accounts/1/deposit \
  -H "Content-Type: application/json" \
  -d '{"amount":10000,"description":"Initial funding"}'
```

## Tech stack

Java 21, Spring Boot, Spring Security, Spring Data JPA, H2, JUnit.
