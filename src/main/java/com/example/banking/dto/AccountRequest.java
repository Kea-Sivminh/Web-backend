package com.example.banking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record AccountRequest(
        @NotBlank(message = "Account name is required")
        String accountName ,
        @NotNull(message = "Balance is required")
        BigDecimal balance
) {
}
