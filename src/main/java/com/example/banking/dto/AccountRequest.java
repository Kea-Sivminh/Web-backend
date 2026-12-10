package com.example.banking.dto;

import java.math.BigDecimal;

public record AccountRequest(
        String accountName ,
        BigDecimal balance
) {
}
