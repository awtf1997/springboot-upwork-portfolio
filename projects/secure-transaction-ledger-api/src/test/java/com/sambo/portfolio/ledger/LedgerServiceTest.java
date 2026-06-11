package com.sambo.portfolio.ledger;

import com.sambo.portfolio.ledger.dto.CreateAccountRequest;
import com.sambo.portfolio.ledger.dto.MoneyRequest;
import com.sambo.portfolio.ledger.dto.TransferRequest;
import com.sambo.portfolio.ledger.service.LedgerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class LedgerServiceTest {
    @Autowired
    LedgerService ledgerService;

    @Test
    void depositAndTransferUpdatesBalances() {
        var first = ledgerService.createAccount(new CreateAccountRequest("Acme", "INR"));
        var second = ledgerService.createAccount(new CreateAccountRequest("Beta", "INR"));

        ledgerService.deposit(first.id(), new MoneyRequest(new BigDecimal("1000.00"), "funding"));
        ledgerService.transfer(first.id(), new TransferRequest(second.id(), new BigDecimal("250.00"), "vendor payment"));

        assertThat(ledgerService.getAccount(first.id()).balance()).isEqualByComparingTo("750.00");
        assertThat(ledgerService.getAccount(second.id()).balance()).isEqualByComparingTo("250.00");
        assertThat(ledgerService.transactions(first.id())).hasSize(2);
    }
}
