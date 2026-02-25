package com.example.testapis.service;

import com.example.testapis.controller.vm.TokenResponseVm;
import com.example.testapis.dto.EmployeeDto;
import jakarta.transaction.SystemException;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

public interface AuthService {

    void signUp(EmployeeDto employeeDto) throws SystemException;

    TokenResponseVm login(EmployeeDto employeeDto) throws SystemException;

}
