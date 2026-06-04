package com.banking.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionResponse {
    private String id;
    private String accountNumber;
    private String type;
    private BigDecimal amount;
    private String description;
    private BigDecimal balanceAfter;
    private LocalDateTime createdAt;

    public TransactionResponse() {}
    public TransactionResponse(String id, String accountNumber, String type, BigDecimal amount, String description, BigDecimal balanceAfter, LocalDateTime createdAt) {
        this.id = id; this.accountNumber = accountNumber; this.type = type; this.amount = amount;
        this.description = description; this.balanceAfter = balanceAfter; this.createdAt = createdAt;
    }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private String id, accountNumber, type, description;
        private BigDecimal amount, balanceAfter;
        private LocalDateTime createdAt;
        public Builder id(String id) { this.id = id; return this; }
        public Builder accountNumber(String accountNumber) { this.accountNumber = accountNumber; return this; }
        public Builder type(String type) { this.type = type; return this; }
        public Builder amount(BigDecimal amount) { this.amount = amount; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder balanceAfter(BigDecimal balanceAfter) { this.balanceAfter = balanceAfter; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public TransactionResponse build() { return new TransactionResponse(id, accountNumber, type, amount, description, balanceAfter, createdAt); }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getBalanceAfter() { return balanceAfter; }
    public void setBalanceAfter(BigDecimal balanceAfter) { this.balanceAfter = balanceAfter; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
