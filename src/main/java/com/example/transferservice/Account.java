package com.example.transferservice;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.math.BigDecimal;

@Entity // Tells Spring this is a database table
public class Account {

    @Id // Marks this field as the unique ID for an account
    private Long id;
    private String currency;
    private BigDecimal balance;

    // --- Getters and Setters (needed for the framework) ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
}