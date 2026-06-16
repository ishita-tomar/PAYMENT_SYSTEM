package com.bank.PAYMENT_SYSTEM.account.dto;

import jakarta.validation.constraints.NotNull;

public class AccountRequest {

    @NotNull(message = "Account type is required")
    private String accountType;

    public AccountRequest() {}

    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }
}

