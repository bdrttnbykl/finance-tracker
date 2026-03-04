package com.bedrettin.finane_tracker.dto;

import com.bedrettin.finane_tracker.entity.Account;
import com.bedrettin.finane_tracker.entity.Budget;
import com.bedrettin.finane_tracker.entity.Category;
import com.bedrettin.finane_tracker.entity.Transaction;

public final class DtoMapper {
    private DtoMapper() {
    }

    public static AccountResponse toResponse(Account account) {
        return new AccountResponse(account.getId(), account.getUsername(), account.getEmail(), account.getCreatedAt());
    }

    public static BudgetResponse toResponse(Budget budget) {
        return new BudgetResponse(budget.getId(), budget.getTitle(), budget.getCurrency(), budget.getOwner().getId(), budget.getCreatedAt());
    }

    public static CategoryResponse toResponse(Category category) {
        return new CategoryResponse(category.getId(), category.getBudget().getId(), category.getTitle(), category.getTxType(), category.getIcon(), category.getCreatedAt());
    }

    public static TransactionResponse toResponse(Transaction transaction) {
        return new TransactionResponse(transaction.getId(), transaction.getBudget().getId(), transaction.getCategory().getId(), transaction.getAmount(), transaction.getNote(), transaction.getCreatedAt());
    }
}
