package com.example.banking.service;

import com.example.banking.dto.AccountRequest;
import com.example.banking.dto.AccountResponse;
import com.example.banking.entity.Account;
import com.example.banking.repository.AccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AccountService {
    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountResponse saveAccount(AccountRequest accountRequest) {
        Account account = new Account();
        account.setAccountName(accountRequest.accountName());
        account.setBalance(accountRequest.balance());
        return AccountResponse.toAccountEntity(accountRepository.save(account));
    }

    public List<AccountResponse> getAll() {
        return accountRepository.findAll()
                .stream()
                .map(AccountResponse::toAccountEntity)
                .toList();
    }

    public AccountResponse getAccountById(Integer id) {
        return AccountResponse.toAccountEntity(findAccountOrthrow(id));
    }

    public AccountResponse updateAccount(Integer id, AccountRequest accountRequest) {
        Account existingAccount = findAccountOrthrow(id);
        existingAccount.setAccountName(accountRequest.accountName());
        existingAccount.setBalance(accountRequest.balance());
        return AccountResponse.toAccountEntity(accountRepository.save(existingAccount));
    }

    public String deleteAccount(Integer id) {
        Account existingAccount = findAccountOrthrow(id);
        accountRepository.delete(existingAccount);
        return "Deleted success";
    }

    private Account findAccountOrthrow(Integer id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Account not found with id: " + id));
    }
}