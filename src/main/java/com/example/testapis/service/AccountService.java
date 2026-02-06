package com.example.testapis.service;

import com.example.testapis.dto.AccountDto;
import com.example.testapis.dto.Exception.IdMustNull;
import jakarta.transaction.SystemException;

import java.util.List;

public interface AccountService {
     List<com.example.testapis.dto.AccountDto> getAccounts();
     void CreateAccount(AccountDto account) throws SystemException, IdMustNull;
     AccountDto EditAccount(AccountDto account) throws SystemException;
     void DeleteAccount(Long id) throws SystemException;
     List<AccountDto> getAccountsByName(String name);
     List<AccountDto> Search(String name);
}
