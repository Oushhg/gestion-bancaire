package com.banking.service;

import com.banking.dto.response.AccountResponse;
import com.banking.exception.ResourceNotFoundException;
import com.banking.exception.UnauthorizedAccessException;
import com.banking.model.Account;
import com.banking.model.User;
import com.banking.repository.AccountRepository;
import com.banking.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public AccountService(AccountRepository accountRepository, UserRepository userRepository) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    public AccountResponse createAccount() {
        User currentUser = getCurrentUser();

        String accountNumber = generateUniqueAccountNumber();

        Account account = Account.builder()
                .accountNumber(accountNumber)
                .user(currentUser)
                .build();

        account = accountRepository.save(account);

        return toResponse(account);
    }

    public List<AccountResponse> getMyAccounts() {
        User currentUser = getCurrentUser();
        return accountRepository.findAllByUser(currentUser)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public AccountResponse getAccountById(UUID accountId) {
        Account account = findAccountById(accountId);
        ensureOwnership(account);
        return toResponse(account);
    }

    public AccountResponse getAccountBalance(UUID accountId) {
        Account account = findAccountById(accountId);
        ensureOwnership(account);
        return toResponse(account);
    }

    // Package-visible for use by TransactionService
    Account findAccountById(UUID accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Account not found with id: " + accountId));
    }

    void ensureOwnership(Account account) {
        User currentUser = getCurrentUser();
        if (!account.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedAccessException("You do not have access to this account");
        }
    }

    private String generateUniqueAccountNumber() {
        Random random = new Random();
        String accountNumber;
        do {
            long number = 1_000_000_000L + (long) (random.nextDouble() * 9_000_000_000L);
            accountNumber = String.valueOf(number);
        } while (accountRepository.existsByAccountNumber(accountNumber));
        return accountNumber;
    }

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));
    }

    private AccountResponse toResponse(Account account) {
        return AccountResponse.builder()
                .id(account.getId().toString())
                .accountNumber(account.getAccountNumber())
                .balance(account.getBalance())
                .ownerUsername(account.getUser().getUsername())
                .createdAt(account.getCreatedAt())
                .build();
    }
}
