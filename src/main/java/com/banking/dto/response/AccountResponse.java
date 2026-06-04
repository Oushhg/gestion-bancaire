package com.banking.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AccountResponse {
    private String id;
    private String accountNumber;
    private BigDecimal balance;
    private String ownerUsername;
    private LocalDateTime createdAt;

    public AccountResponse() {}
    public AccountResponse(String id, String accountNumber, BigDecimal balance, String ownerUsername, LocalDateTime createdAt) {
        this.id = id; this.accountNumber = accountNumber; this.balance = balance; this.ownerUsername = ownerUsername; this.createdAt = createdAt;
    }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private String id, accountNumber, ownerUsername;
        private BigDecimal balance;
        private LocalDateTime createdAt;
        public Builder id(String id) { this.id = id; return this; }
        public Builder accountNumber(String accountNumber) { this.accountNumber = accountNumber; return this; }
        public Builder balance(BigDecimal balance) { this.balance = balance; return this; }
        public Builder ownerUsername(String ownerUsername) { this.ownerUsername = ownerUsername; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public AccountResponse build() { return new AccountResponse(id, accountNumber, balance, ownerUsername, createdAt); }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
    public String getOwnerUsername() { return ownerUsername; }
    public void setOwnerUsername(String ownerUsername) { this.ownerUsername = ownerUsername; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
