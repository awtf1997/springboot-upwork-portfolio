package com.sambo.portfolio.ledger.controller;

import com.sambo.portfolio.ledger.dto.*;
import com.sambo.portfolio.ledger.service.LedgerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final LedgerService ledgerService;

    public AccountController(LedgerService ledgerService) {
        this.ledgerService = ledgerService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse create(@Valid @RequestBody CreateAccountRequest request) {
        return ledgerService.createAccount(request);
    }

    @GetMapping("/{accountId}")
    public AccountResponse get(@PathVariable Long accountId) {
        return ledgerService.getAccount(accountId);
    }

    @PostMapping("/{accountId}/deposit")
    public AccountResponse deposit(@PathVariable Long accountId, @Valid @RequestBody MoneyRequest request) {
        return ledgerService.deposit(accountId, request);
    }

    @PostMapping("/{accountId}/withdraw")
    public AccountResponse withdraw(@PathVariable Long accountId, @Valid @RequestBody MoneyRequest request) {
        return ledgerService.withdraw(accountId, request);
    }

    @PostMapping("/{accountId}/transfer")
    public List<TransactionResponse> transfer(@PathVariable Long accountId, @Valid @RequestBody TransferRequest request) {
        return ledgerService.transfer(accountId, request);
    }

    @GetMapping("/{accountId}/transactions")
    public List<TransactionResponse> transactions(@PathVariable Long accountId) {
        return ledgerService.transactions(accountId);
    }
}
