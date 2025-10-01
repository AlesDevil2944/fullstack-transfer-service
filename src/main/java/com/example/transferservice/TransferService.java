package com.example.transferservice;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.Optional;

@Service // Marks this class as a provider of a business service
public class TransferService {

    private final AccountRepository accountRepository;

    public TransferService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional // Ensures the whole transfer succeeds or fails together
    public void transferMoney(Long idFrom, Long idTo, BigDecimal amount) {
        // Find the accounts from the database
        Account fromAccount = accountRepository.findById(idFrom)
                .orElseThrow(() -> new RuntimeException("Account " + idFrom + " not found!"));
        Account toAccount = accountRepository.findById(idTo)
                .orElseThrow(() -> new RuntimeException("Account " + idTo + " not found!"));

        // Check for sufficient funds
        if (fromAccount.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds!");
        }

        // Perform the transfer
        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));

        // Save the updated accounts back to the database
        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);
    }
}