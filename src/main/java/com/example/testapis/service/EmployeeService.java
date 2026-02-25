package com.example.testapis.service;

import com.example.testapis.dto.EmployeeDto;
import jakarta.transaction.SystemException;


public interface EmployeeService {

    EmployeeDto getEmployeeByUserName(String userName) throws SystemException;
    EmployeeDto addEmployee(EmployeeDto employeeDto) throws SystemException;
}
