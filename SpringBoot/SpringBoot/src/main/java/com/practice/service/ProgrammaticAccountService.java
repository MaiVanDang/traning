package com.practice.service;

import com.practice.entity.Account;
import com.practice.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

@Service
public class ProgrammaticAccountService {

    private final TransactionTemplate transactionTemplate;
    private final AccountRepository accountRepository;

    @Autowired
    public ProgrammaticAccountService(PlatformTransactionManager transactionManager,
                                      AccountRepository accountRepository) {
        this.transactionTemplate = new TransactionTemplate(transactionManager);
        this.accountRepository = accountRepository;
    }

    public void transfer(long fromId, long toId, double amount) {
        transactionTemplate.executeWithoutResult(status -> {
            Account from = accountRepository.findById(fromId)
                    .orElseThrow(() -> new RuntimeException("Sender not found"));
            Account to = accountRepository.findById(toId)
                    .orElseThrow(() -> new RuntimeException("Receiver not found"));

            from.setBalance(from.getBalance() - amount);
            accountRepository.save(from);

            if (amount > 1000) {
                throw new RuntimeException("Simulated error - rollback programmatic");
            }

            to.setBalance(to.getBalance() + amount);
            accountRepository.save(to);
        });
    }
}
