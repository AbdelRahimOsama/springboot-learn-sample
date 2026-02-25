package com.example.testapis.controller;
import com.example.testapis.Enums.RoleEnum;
import com.example.testapis.dto.AccountDto;
import com.example.testapis.dto.Exception.IdMustNull;
import com.example.testapis.service.AccountService;
import com.example.testapis.service.AuthService;
import jakarta.transaction.SystemException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
public class AccountController {

    @Autowired
    private AccountService accountService;

    @Autowired
    private AuthService authService;

    @GetMapping("/health")
    public String health() {
        return "OK";
    }


    String admin = RoleEnum.ADMIN.toString();
    //@PreAuthorize("hasRole('"+ Role.ADMIN +"')")
    @GetMapping("/Account/AllAccounts")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<AccountDto>> getAccounts() {
        return ResponseEntity.ok(accountService.getAccounts());
    }

    @PostMapping("/Account/CreateAccount")
    public ResponseEntity<Void> CreateAccount(@RequestBody @Valid AccountDto account) throws IdMustNull,SystemException {
        accountService.CreateAccount(account);
        return ResponseEntity.created(URI.create("/Account/CreateAccount")).build();
    }

    @PutMapping("/Account/EditAccount")
    public ResponseEntity<AccountDto> EditAccount(@RequestBody AccountDto account)throws SystemException{
        return ResponseEntity.ok(accountService.EditAccount(account));
    }

//    @DeleteMapping("/Account/DeleteAccount")
//    Account/DeleteAccount?asd=5
//    public void DeleteAccount(@RequestParam("asd") Long id){accountService.DeleteAccount(id);}
//    DeleteMapping("/Account/DeleteAccount/{id}")

    @DeleteMapping("/Account/DeleteAccount/id={id}")
    public ResponseEntity<Void> DeleteAccount (@PathVariable Long id) throws SystemException{
       accountService.DeleteAccount(id);
        return  ResponseEntity.noContent().build();
    }

    @GetMapping("/Account/AcnountByName")
    public  List<AccountDto> getAccountsByName(@RequestParam String name) {
        return accountService.getAccountsByName(name);
    }

    @GetMapping("/Account/AcnountByNearName")
    public  List<AccountDto> Search(@RequestParam String name) {
        return accountService.Search(name);
    }
}