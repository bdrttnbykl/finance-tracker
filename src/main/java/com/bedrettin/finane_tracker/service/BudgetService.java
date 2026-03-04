package com.bedrettin.finane_tracker.service;

import com.bedrettin.finane_tracker.dto.BudgetCreateRequest;
import com.bedrettin.finane_tracker.dto.BudgetPatchRequest;
import com.bedrettin.finane_tracker.dto.BudgetUpdateRequest;
import com.bedrettin.finane_tracker.entity.Account;
import com.bedrettin.finane_tracker.entity.Budget;
import com.bedrettin.finane_tracker.exception.ResourceNotFoundException;
import com.bedrettin.finane_tracker.repository.AccountRepository;
import com.bedrettin.finane_tracker.repository.BudgetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final AccountRepository accountRepository;

    public BudgetService(BudgetRepository budgetRepository, AccountRepository accountRepository) {
        this.budgetRepository = budgetRepository;
        this.accountRepository = accountRepository;
    }

    public Budget create(BudgetCreateRequest req) {
        Account account = accountRepository.findById(req.ownerId())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + req.ownerId()));

        Budget budget = new Budget();
        budget.setTitle(req.title());
        budget.setCurrency(req.currency());
        budget.setOwner(account);

        return budgetRepository.save(budget);
    }

    public List<Budget> findAll(Long ownerId) {
        if (ownerId == null) {
            return budgetRepository.findAll();
        }
        return budgetRepository.findByOwnerId(ownerId);
    }

    public Budget findById(Long id) {
        return budgetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Budget not found: " + id));
    }

    public void delete(Long id) {
        Budget budget = findById(id);
        budgetRepository.delete(budget);
    }

    public Budget update(Long id, BudgetUpdateRequest req) {
        Budget budget = findById(id);
        Account owner = accountRepository.findById(req.ownerId())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + req.ownerId()));

        budget.setTitle(req.title());
        budget.setCurrency(req.currency());
        budget.setOwner(owner);
        return budgetRepository.save(budget);
    }

    public Budget patch(Long id, BudgetPatchRequest req) {
        Budget budget = findById(id);

        if (req.ownerId() != null) {
            Account owner = accountRepository.findById(req.ownerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Account not found: " + req.ownerId()));
            budget.setOwner(owner);
        }
        if (req.title() != null && !req.title().isBlank()) {
            budget.setTitle(req.title());
        }
        if (req.currency() != null && !req.currency().isBlank()) {
            budget.setCurrency(req.currency());
        }

        return budgetRepository.save(budget);
    }
}
