package com.bedrettin.finane_tracker.controller;

import com.bedrettin.finane_tracker.dto.CategoryCreateRequest;
import com.bedrettin.finane_tracker.dto.CategoryPatchRequest;
import com.bedrettin.finane_tracker.dto.CategoryResponse;
import com.bedrettin.finane_tracker.dto.CategoryUpdateRequest;
import com.bedrettin.finane_tracker.dto.DtoMapper;
import com.bedrettin.finane_tracker.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public CategoryResponse createCategory(@Valid @RequestBody CategoryCreateRequest req) {
        return DtoMapper.toResponse(categoryService.create(req));
    }

    @GetMapping
    public List<CategoryResponse> list(@RequestParam(required = false) Long budgetId) {
        return categoryService.findAll(budgetId).stream().map(DtoMapper::toResponse).toList();
    }

    @GetMapping("/{id}")
    public CategoryResponse get(@PathVariable Long id) {
        return DtoMapper.toResponse(categoryService.findById(id));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        categoryService.delete(id);
    }

    @PutMapping("/{id}")
    public CategoryResponse update(@PathVariable Long id, @Valid @RequestBody CategoryUpdateRequest req) {
        return DtoMapper.toResponse(categoryService.update(id, req));
    }

    @PatchMapping("/{id}")
    public CategoryResponse patch(@PathVariable Long id, @RequestBody CategoryPatchRequest req) {
        return DtoMapper.toResponse(categoryService.patch(id, req));
    }
}
