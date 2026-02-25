package com.example.testapis.service.impl;

import com.example.testapis.Config.TokenHandler;
import com.example.testapis.controller.vm.TokenResponseVm;
import com.example.testapis.dto.EmployeeDto;
import com.example.testapis.repo.EmployeeRepo;
import com.example.testapis.service.AuthService;
import com.example.testapis.service.EmployeeService;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private EmployeeRepo employeeRepo;

    @Autowired
    private TokenHandler tokenHandler;

    @Override
    public void signUp(EmployeeDto employeeDto) throws SystemException {
        employeeService.addEmployee(employeeDto);
    }

    @Override
    public TokenResponseVm login(EmployeeDto employeeDto) throws SystemException {
        EmployeeDto employeeExist= employeeService.getEmployeeByUserName(employeeDto.getUsername());
        if(Objects.nonNull(employeeExist)){
            return new TokenResponseVm(tokenHandler.generateToken(employeeExist));
        }
        return null;
    }


}
