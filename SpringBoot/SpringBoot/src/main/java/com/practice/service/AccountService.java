package com.practice.service;

import com.practice.entity.Account;
import com.practice.repository.AccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Transactional
    public void transfer(Long fromId, Long toId, double amount) {
        Account from = accountRepository.findById(fromId)
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        Account to = accountRepository.findById(toId)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        if (from.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        from.setBalance(from.getBalance() - amount);
        accountRepository.save(from);

        // Simulate error
        if (amount > 1000) {
            throw new RuntimeException("Amount too large -> simulate error to rollback");
        }

        to.setBalance(to.getBalance() + amount);
        accountRepository.save(to);
    }
}