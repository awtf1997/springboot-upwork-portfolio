package com.sambo.portfolio.ledger.repository;

import com.sambo.portfolio.ledger.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
