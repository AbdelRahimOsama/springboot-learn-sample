package com.example.testapis.service.impl;

import com.example.testapis.Mapper.AccountMapper;
import com.example.testapis.dto.AccountDto;
import com.example.testapis.dto.Exception.IdMustNull;
import com.example.testapis.model.Account;
import com.example.testapis.repo.AccountRepo;
import jakarta.transaction.SystemException;
import org.jspecify.annotations.NonNull;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements com.example.testapis.service.AccountService {

    @Autowired
    private AccountRepo accountRepo;

//    @Autowired
//    private ModelMapper modelMapper;


    @Override
    public List<AccountDto> getAccounts(){

        return extractAccountDtos(accountRepo.findAll());
    }

    @Override
    public void CreateAccount(AccountDto accountDto) throws IdMustNull,SystemException {

        if(Objects.nonNull(accountDto.getSpecida())){
           throw new IdMustNull("error.id.null");
        }
        if(Objects.isNull(accountDto.getName())){
           throw new SystemException("name is required");
        }
        if(Objects.isNull(accountDto.getPhone())){
            throw new SystemException("phone is required");
        }
        Account account =AccountMapper.INSTANCE.toAccount(accountDto);
        accountRepo.save(account);
    }

    @Override
    public AccountDto EditAccount(AccountDto accountDto) throws SystemException{
        if(Objects.isNull(accountDto.getSpecida())){
            throw new SystemException("id must be null");
        }
        return AccountMapper.INSTANCE.toAccountDto(accountRepo.save(AccountMapper.INSTANCE.toAccount(accountDto)));
    }

    @Override
    public void DeleteAccount(Long id) throws SystemException {
        Optional<Account> account = accountRepo.findById(id);
        if(account.isPresent()){
            throw new SystemException("Account not found with id " + id);
        }
        accountRepo.deleteById(id);
    }

    @Override
    public List<AccountDto> getAccountsByName(String name) {

        return extractAccountDtos(accountRepo.findByName(name));
    }

    @Override
    public List<AccountDto> Search(String name) {

        return extractAccountDtos(accountRepo.search(name));
    }


    private @NonNull List<AccountDto> extractAccountDtos(@NonNull List<Account> accounts) {
        return accounts.stream().map(account ->
                AccountMapper.INSTANCE.toAccountDto(account)).collect(Collectors.toList());
    }

}
