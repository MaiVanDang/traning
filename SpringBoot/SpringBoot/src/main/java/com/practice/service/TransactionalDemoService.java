package com.practice.service;

import com.practice.entity.Account;
import com.practice.repository.AccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

@Service
@Transactional // Áp dụng mặc định cho tất cả public methods
public class TransactionalDemoService {

    @Autowired
    private AccountRepository accountRepository;

    // Mặc định transaction -> rollback nếu có RuntimeException
    public void classLevelTransaction(Long fromId, Long toId, double amount) throws Exception{
        Account from = accountRepository.findById(fromId).orElseThrow();
        Account to = accountRepository.findById(toId).orElseThrow();

        from.setBalance(from.getBalance() - amount);
        accountRepository.save(from);

        if (amount > 500 && amount <= 1000) {
            throw new RuntimeException("Simulated exception at class level");
        }

        if (amount > 1000) { //Có bắt được nhưng không xảy ra rollback
            throw new Exception("Checked exception with rollback");
        }

        to.setBalance(to.getBalance() + amount);
        accountRepository.save(to);
    }

    // Ghi đè: rollback cho cả checked exception
    @Transactional(rollbackOn = Exception.class)
    public void methodLevelCustomRollback(Long fromId, Long toId, double amount) throws Exception {
        Account from = accountRepository.findById(fromId).orElseThrow();
        Account to = accountRepository.findById(toId).orElseThrow();

        from.setBalance(from.getBalance() - amount);
        accountRepository.save(from);

        if (amount > 1000) {
            throw new Exception("Checked exception with rollback");
        }

        to.setBalance(to.getBalance() + amount);
        accountRepository.save(to);
    }

    // Không rollback khi exception bị bắt và không ném lại
    public void catchAndSuppress(Long fromId, Long toId, double amount) {
        try {
            classLevelTransaction(fromId, toId, amount);
        } catch (Exception e) {
            System.out.println("Caught exception, transaction might be committed");
        }
    }

    // Gọi nội bộ → @Transactional không có tác dụng nếu gọi trong cùng lớp
    public void callInternalMethod(Long fromId, Long toId, double amount) {
        internalMethod(fromId, toId, amount);
    }

    @Transactional
    public void internalMethod(Long fromId, Long toId, double amount) {
        Account from = accountRepository.findById(fromId).orElseThrow();
        from.setBalance(from.getBalance() - amount);
        accountRepository.save(from);
        throw new RuntimeException("Exception in internal method (should rollback but won't if self-invoked)");
    }

    // Dùng TransactionAspectSupport để đánh dấu rollback thủ công
    public void manualRollback(Long fromId, Long toId, double amount) {
        Account from = accountRepository.findById(fromId).orElseThrow();
        from.setBalance(from.getBalance() - amount);
        accountRepository.save(from);

        TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
    }
}
