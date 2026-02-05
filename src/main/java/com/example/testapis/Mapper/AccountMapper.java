package com.example.testapis.Mapper;

import com.example.testapis.dto.AccountDto;
import com.example.testapis.model.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AccountMapper {

    AccountMapper INSTANCE = Mappers.getMapper(AccountMapper.class);

    @Mapping(source = "id",target ="specida")
    @Mapping(target = "phone",ignore = true)
    AccountDto toAccountDto(Account account);

    @Mapping(target = "id",source ="specida")
    Account toAccount(AccountDto accountDto);

}
