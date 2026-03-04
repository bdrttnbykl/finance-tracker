package com.bedrettin.finane_tracker.service;

import com.bedrettin.finane_tracker.dto.CategoryCreateRequest;
import com.bedrettin.finane_tracker.dto.CategoryPatchRequest;
import com.bedrettin.finane_tracker.dto.CategoryUpdateRequest;
import com.bedrettin.finane_tracker.entity.Budget;
import com.bedrettin.finane_tracker.entity.Category;
import com.bedrettin.finane_tracker.exception.ResourceNotFoundException;
import com.bedrettin.finane_tracker.repository.BudgetRepository;
import com.bedrettin.finane_tracker.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final BudgetRepository budgetRepository;

    public CategoryService(CategoryRepository categoryRepository, BudgetRepository budgetRepository) {
        this.categoryRepository = categoryRepository;
        this.budgetRepository = budgetRepository;
    }

    public Category create(CategoryCreateRequest req) {
        Budget budget = budgetRepository.findById(req.budgetId())
                .orElseThrow(() -> new ResourceNotFoundException("Budget not found: " + req.budgetId()));

        Category category = new Category();
        category.setBudget(budget);
        category.setTitle(req.title());
        category.setTxType(req.txType());
        category.setIcon(req.icon());

        return categoryRepository.save(category);
    }

    public List<Category> findAll(Long budgetId) {
        if (budgetId == null) {
            return categoryRepository.findAll();
        }
        return categoryRepository.findByBudgetId(budgetId);
    }

    public Category findById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + id));
    }

    public void delete(Long id) {
        Category category = findById(id);
        categoryRepository.delete(category);
    }

    public Category update(Long id, CategoryUpdateRequest req) {
        Category category = findById(id);
        Budget budget = budgetRepository.findById(req.budgetId())
                .orElseThrow(() -> new ResourceNotFoundException("Budget not found: " + req.budgetId()));

        category.setBudget(budget);
        category.setTitle(req.title());
        category.setTxType(req.txType());
        category.setIcon(req.icon());
        return categoryRepository.save(category);
    }

    public Category patch(Long id, CategoryPatchRequest req) {
        Category category = findById(id);

        if (req.budgetId() != null) {
            Budget budget = budgetRepository.findById(req.budgetId())
                    .orElseThrow(() -> new ResourceNotFoundException("Budget not found: " + req.budgetId()));
            category.setBudget(budget);
        }
        if (req.title() != null && !req.title().isBlank()) {
            category.setTitle(req.title());
        }
        if (req.txType() != null) {
            category.setTxType(req.txType());
        }
        if (req.icon() != null) {
            category.setIcon(req.icon());
        }

        return categoryRepository.save(category);
    }
}
