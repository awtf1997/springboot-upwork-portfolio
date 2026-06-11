package com.sambo.portfolio.ledger.dto;

import com.sambo.portfolio.ledger.domain.TransactionType;
import java.math.BigDecimal;
import java.time.Instant;

public record TransactionResponse(
        Long id,
        Long accountId,
        TransactionType type,
        BigDecimal amount,
        String description,
        Instant createdAt
) {}
