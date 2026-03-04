package com.bedrettin.finane_tracker.repository;

import com.bedrettin.finane_tracker.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByBudgetId(Long budgetId);
}
