package com.bedrettin.finane_tracker.controller;

import com.bedrettin.finane_tracker.dto.BudgetCreateRequest;
import com.bedrettin.finane_tracker.dto.BudgetPatchRequest;
import com.bedrettin.finane_tracker.dto.BudgetResponse;
import com.bedrettin.finane_tracker.dto.BudgetUpdateRequest;
import com.bedrettin.finane_tracker.dto.DtoMapper;
import com.bedrettin.finane_tracker.service.BudgetService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/budgets")
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @PostMapping
    public BudgetResponse createBudget(@Valid @RequestBody BudgetCreateRequest req) {
        return DtoMapper.toResponse(budgetService.create(req));
    }

    @GetMapping
    public List<BudgetResponse> list(@RequestParam(required = false) Long ownerId) {
        return budgetService.findAll(ownerId).stream().map(DtoMapper::toResponse).toList();
    }

    @GetMapping("/{id}")
    public BudgetResponse get(@PathVariable Long id) {
        return DtoMapper.toResponse(budgetService.findById(id));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        budgetService.delete(id);
    }

    @PutMapping("/{id}")
    public BudgetResponse update(@PathVariable Long id, @Valid @RequestBody BudgetUpdateRequest req) {
        return DtoMapper.toResponse(budgetService.update(id, req));
    }

    @PatchMapping("/{id}")
    public BudgetResponse patch(@PathVariable Long id, @RequestBody BudgetPatchRequest req) {
        return DtoMapper.toResponse(budgetService.patch(id, req));
    }
}
