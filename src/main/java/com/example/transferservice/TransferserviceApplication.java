package com.example.transferservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.math.BigDecimal;

@SpringBootApplication
public class TransferserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TransferserviceApplication.class, args);
    }

    // This code runs once when the application starts
    @Bean
    public CommandLineRunner initialData(AccountRepository accountRepository) {
        return args -> {
            // Create Account 1
            Account account1 = new Account();
            account1.setId(1L); // The L means the number is a Long
            account1.setCurrency("USD");
            account1.setBalance(new BigDecimal("1000.00"));
            accountRepository.save(account1);

            // Create Account 2
            Account account2 = new Account();
            account2.setId(2L);
            account2.setCurrency("EUR");
            account2.setBalance(new BigDecimal("500.00"));
            accountRepository.save(account2);
            
            System.out.println("--- Sample accounts created! ---");
        };
    }
}