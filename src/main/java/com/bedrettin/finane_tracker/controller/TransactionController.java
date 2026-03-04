package com.bedrettin.finane_tracker.controller;

import com.bedrettin.finane_tracker.dto.TransactionCreateRequest;
import com.bedrettin.finane_tracker.dto.DtoMapper;
import com.bedrettin.finane_tracker.dto.TransactionPatchRequest;
import com.bedrettin.finane_tracker.dto.TransactionResponse;
import com.bedrettin.finane_tracker.dto.TransactionUpdateRequest;
import com.bedrettin.finane_tracker.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public TransactionResponse create(@Valid @RequestBody TransactionCreateRequest req) {
        return DtoMapper.toResponse(transactionService.create(req));
    }

    @GetMapping
    public List<TransactionResponse> list() {
        return transactionService.findAll().stream().map(DtoMapper::toResponse).toList();
    }

    @GetMapping("/{id}")
    public TransactionResponse get(@PathVariable Long id) {
        return DtoMapper.toResponse(transactionService.findById(id));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        transactionService.delete(id);
    }

    @PutMapping("/{id}")
    public TransactionResponse update(@PathVariable Long id, @Valid @RequestBody TransactionUpdateRequest req) {
        return DtoMapper.toResponse(transactionService.update(id, req));
    }

    @PatchMapping("/{id}")
    public TransactionResponse patch(@PathVariable Long id, @RequestBody TransactionPatchRequest req) {
        return DtoMapper.toResponse(transactionService.patch(id, req));
    }
}
