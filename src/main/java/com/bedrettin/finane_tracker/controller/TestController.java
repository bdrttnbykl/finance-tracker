package com.bedrettin.finane_tracker.controller;

import com.bedrettin.finane_tracker.entity.Account;
import com.bedrettin.finane_tracker.repository.AccountRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/test")
public class TestController {

    private final AccountRepository accountRepository;

    public TestController(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @GetMapping("/create")
    public String create() {
        Account account = new Account();
        account.setUsername("bedrettin");
        account.setEmail("b@b.com");
        account.setPassword("123");

        accountRepository.save(account);

        return "Account created";
    }
}