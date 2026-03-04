package com.bedrettin.finane_tracker.service;

import com.bedrettin.finane_tracker.dto.AccountCreateRequest;
import com.bedrettin.finane_tracker.dto.AccountPatchRequest;
import com.bedrettin.finane_tracker.dto.AccountUpdateRequest;
import com.bedrettin.finane_tracker.entity.Account;
import com.bedrettin.finane_tracker.exception.ConflictException;
import com.bedrettin.finane_tracker.exception.ResourceNotFoundException;
import com.bedrettin.finane_tracker.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account create(AccountCreateRequest req) {
        if (accountRepository.findByUsername(req.username()).isPresent()) {
            throw new ConflictException("Username already exists");
        }
        if (accountRepository.findByEmail(req.email()).isPresent()) {
            throw new ConflictException("Email already exists");
        }

        Account account = new Account();
        account.setUsername(req.username());
        account.setEmail(req.email());
        account.setPassword(req.password());
        return accountRepository.save(account);
    }

    public List<Account> findAll() {
        return accountRepository.findAll();
    }

    public Account findById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + id));
    }

    public void delete(Long id) {
        Account account = findById(id);
        accountRepository.delete(account);
    }

    public Account update(Long id, AccountUpdateRequest req) {
        Account account = findById(id);
        validateUsername(req.username(), id);
        validateEmail(req.email(), id);

        account.setUsername(req.username());
        account.setEmail(req.email());
        account.setPassword(req.password());
        return accountRepository.save(account);
    }

    public Account patch(Long id, AccountPatchRequest req) {
        Account account = findById(id);

        if (req.username() != null && !req.username().isBlank()) {
            validateUsername(req.username(), id);
            account.setUsername(req.username());
        }
        if (req.email() != null && !req.email().isBlank()) {
            validateEmail(req.email(), id);
            account.setEmail(req.email());
        }
        if (req.password() != null && !req.password().isBlank()) {
            account.setPassword(req.password());
        }

        return accountRepository.save(account);
    }

    private void validateUsername(String username, Long currentId) {
        accountRepository.findByUsername(username)
                .filter(found -> !found.getId().equals(currentId))
                .ifPresent(found -> {
                    throw new ConflictException("Username already exists");
                });
    }

    private void validateEmail(String email, Long currentId) {
        accountRepository.findByEmail(email)
                .filter(found -> !found.getId().equals(currentId))
                .ifPresent(found -> {
                    throw new ConflictException("Email already exists");
                });
    }
}
