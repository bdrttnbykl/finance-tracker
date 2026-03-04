package com.bedrettin.finane_tracker.controller;

import com.bedrettin.finane_tracker.dto.AccountCreateRequest;
import com.bedrettin.finane_tracker.dto.AccountPatchRequest;
import com.bedrettin.finane_tracker.dto.AccountResponse;
import com.bedrettin.finane_tracker.dto.AccountUpdateRequest;
import com.bedrettin.finane_tracker.dto.DtoMapper;
import com.bedrettin.finane_tracker.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public AccountResponse create(@Valid @RequestBody AccountCreateRequest req) {
        return DtoMapper.toResponse(accountService.create(req));
    }

    @GetMapping
    public List<AccountResponse> list() {
        return accountService.findAll().stream().map(DtoMapper::toResponse).toList();
    }

    @GetMapping("/{id}")
    public AccountResponse get(@PathVariable Long id) {
        return DtoMapper.toResponse(accountService.findById(id));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        accountService.delete(id);
    }

    @PutMapping("/{id}")
    public AccountResponse update(@PathVariable Long id, @Valid @RequestBody AccountUpdateRequest req) {
        return DtoMapper.toResponse(accountService.update(id, req));
    }

    @PatchMapping("/{id}")
    public AccountResponse patch(@PathVariable Long id, @Valid @RequestBody AccountPatchRequest req) {
        return DtoMapper.toResponse(accountService.patch(id, req));
    }
}
