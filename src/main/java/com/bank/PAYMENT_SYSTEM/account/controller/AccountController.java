package com.bank.PAYMENT_SYSTEM.account.controller;

import com.bank.PAYMENT_SYSTEM.account.dto.AccountRequest;
import com.bank.PAYMENT_SYSTEM.account.dto.AccountResponse;
import com.bank.PAYMENT_SYSTEM.account.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<AccountResponse> createAccount(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody AccountRequest request) {
        return ResponseEntity.ok(accountService.createAccount(userDetails.getUsername(), request));
    }

    @GetMapping
    public ResponseEntity<List<AccountResponse>> getMyAccounts(
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(accountService.getMyAccounts(userDetails.getUsername()));
    }
}

