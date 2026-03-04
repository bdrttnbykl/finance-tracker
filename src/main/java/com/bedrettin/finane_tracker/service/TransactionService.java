package com.bedrettin.finane_tracker.service;

import com.bedrettin.finane_tracker.dto.TransactionCreateRequest;
import com.bedrettin.finane_tracker.dto.TransactionPatchRequest;
import com.bedrettin.finane_tracker.dto.TransactionUpdateRequest;
import com.bedrettin.finane_tracker.entity.Budget;
import com.bedrettin.finane_tracker.entity.Category;
import com.bedrettin.finane_tracker.entity.Transaction;
import com.bedrettin.finane_tracker.exception.ResourceNotFoundException;
import com.bedrettin.finane_tracker.repository.BudgetRepository;
import com.bedrettin.finane_tracker.repository.CategoryRepository;
import com.bedrettin.finane_tracker.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final BudgetRepository budgetRepository;
    private final CategoryRepository categoryRepository;

    public TransactionService(TransactionRepository transactionRepository,
                              BudgetRepository budgetRepository,
                              CategoryRepository categoryRepository) {
        this.transactionRepository = transactionRepository;
        this.budgetRepository = budgetRepository;
        this.categoryRepository = categoryRepository;
    }

    public Transaction create(TransactionCreateRequest req) {
        Budget budget = budgetRepository.findById(req.budgetId())
                .orElseThrow(() -> new ResourceNotFoundException("Budget not found: " + req.budgetId()));

        Category category = categoryRepository.findById(req.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + req.categoryId()));

        Transaction transaction = new Transaction();
        transaction.setBudget(budget);
        transaction.setCategory(category);
        transaction.setAmount(req.amount());
        transaction.setNote(req.note());

        return transactionRepository.save(transaction);
    }

    public List<Transaction> findAll() {
        return transactionRepository.findAll();
    }

    public Transaction findById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found: " + id));
    }

    public void delete(Long id) {
        Transaction transaction = findById(id);
        transactionRepository.delete(transaction);
    }

    public Transaction update(Long id, TransactionUpdateRequest req) {
        Transaction transaction = findById(id);
        Budget budget = budgetRepository.findById(req.budgetId())
                .orElseThrow(() -> new ResourceNotFoundException("Budget not found: " + req.budgetId()));
        Category category = categoryRepository.findById(req.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + req.categoryId()));

        transaction.setBudget(budget);
        transaction.setCategory(category);
        transaction.setAmount(req.amount());
        transaction.setNote(req.note());
        return transactionRepository.save(transaction);
    }

    public Transaction patch(Long id, TransactionPatchRequest req) {
        Transaction transaction = findById(id);

        if (req.budgetId() != null) {
            Budget budget = budgetRepository.findById(req.budgetId())
                    .orElseThrow(() -> new ResourceNotFoundException("Budget not found: " + req.budgetId()));
            transaction.setBudget(budget);
        }
        if (req.categoryId() != null) {
            Category category = categoryRepository.findById(req.categoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + req.categoryId()));
            transaction.setCategory(category);
        }
        if (req.amount() != null) {
            transaction.setAmount(req.amount());
        }
        if (req.note() != null) {
            transaction.setNote(req.note());
        }

        return transactionRepository.save(transaction);
    }
}
