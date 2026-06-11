package com.sambo.portfolio.ledger.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record AccountResponse(
        Long id,
        String customerName,
        String currency,
        BigDecimal balance,
        Instant createdAt
) {}
