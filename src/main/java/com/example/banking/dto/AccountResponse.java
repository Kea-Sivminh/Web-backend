package com.example.banking.dto;

import com.example.banking.entity.Account;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.Builder;
import org.yaml.snakeyaml.events.Event;

import java.math.BigDecimal;
@Builder
public record AccountResponse(
        Integer id,
        String accountname,
        BigDecimal balance
) {
    public static AccountResponse toAccountEntity(Account account){
        return new AccountResponse(
                account.getId(),
                account.getAccountName(),
                account.getBalance()
        );
    }
}
