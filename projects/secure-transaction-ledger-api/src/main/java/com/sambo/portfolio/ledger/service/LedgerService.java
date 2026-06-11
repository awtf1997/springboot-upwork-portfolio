package com.sambo.portfolio.ledger.service;

import com.sambo.portfolio.ledger.domain.Account;
import com.sambo.portfolio.ledger.domain.Transaction;
import com.sambo.portfolio.ledger.domain.TransactionType;
import com.sambo.portfolio.ledger.dto.*;
import com.sambo.portfolio.ledger.exception.BadRequestException;
import com.sambo.portfolio.ledger.exception.ResourceNotFoundException;
import com.sambo.portfolio.ledger.repository.AccountRepository;
import com.sambo.portfolio.ledger.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class LedgerService {
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public LedgerService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Transactional
    public AccountResponse createAccount(CreateAccountRequest request) {
        Account account = accountRepository.save(new Account(request.customerName(), request.currency()));
        return toAccountResponse(account);
    }

    @Transactional(readOnly = true)
    public AccountResponse getAccount(Long accountId) {
        return toAccountResponse(getExistingAccount(accountId));
    }

    @Transactional
    public AccountResponse deposit(Long accountId, MoneyRequest request) {
        Account account = getExistingAccount(accountId);
        account.credit(request.amount());
        transactionRepository.save(new Transaction(account, TransactionType.DEPOSIT, request.amount(), request.description()));
        return toAccountResponse(account);
    }

    @Transactional
    public AccountResponse withdraw(Long accountId, MoneyRequest request) {
        Account account = getExistingAccount(accountId);
        ensureFunds(account, request.amount());
        account.debit(request.amount());
        transactionRepository.save(new Transaction(account, TransactionType.WITHDRAWAL, request.amount(), request.description()));
        return toAccountResponse(account);
    }

    @Transactional
    public List<TransactionResponse> transfer(Long fromAccountId, TransferRequest request) {
        if (fromAccountId.equals(request.toAccountId())) {
            throw new BadRequestException("source and destination accounts must be different");
        }
        Account from = getExistingAccount(fromAccountId);
        Account to = getExistingAccount(request.toAccountId());
        if (!from.getCurrency().equals(to.getCurrency())) {
            throw new BadRequestException("cross-currency transfers are not supported in this demo");
        }
        ensureFunds(from, request.amount());

        from.debit(request.amount());
        to.credit(request.amount());

        Transaction out = transactionRepository.save(new Transaction(from, TransactionType.TRANSFER_OUT, request.amount(), request.description()));
        Transaction in = transactionRepository.save(new Transaction(to, TransactionType.TRANSFER_IN, request.amount(), request.description()));
        return List.of(toTransactionResponse(out), toTransactionResponse(in));
    }

    @Transactional(readOnly = true)
    public List<TransactionResponse> transactions(Long accountId) {
        getExistingAccount(accountId);
        return transactionRepository.findByAccountIdOrderByCreatedAtDesc(accountId).stream()
                .map(this::toTransactionResponse)
                .toList();
    }

    private Account getExistingAccount(Long accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("account not found: " + accountId));
    }

    private void ensureFunds(Account account, BigDecimal amount) {
        if (account.getBalance().compareTo(amount) < 0) {
            throw new BadRequestException("insufficient funds");
        }
    }

    private AccountResponse toAccountResponse(Account account) {
        return new AccountResponse(account.getId(), account.getCustomerName(), account.getCurrency(), account.getBalance(), account.getCreatedAt());
    }

    private TransactionResponse toTransactionResponse(Transaction transaction) {
        return new TransactionResponse(
                transaction.getId(),
                transaction.getAccount().getId(),
                transaction.getType(),
                transaction.getAmount(),
                transaction.getDescription(),
                transaction.getCreatedAt()
        );
    }
}
