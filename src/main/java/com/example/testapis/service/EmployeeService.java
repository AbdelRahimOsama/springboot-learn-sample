package com.example.testapis.service;

import com.example.testapis.dto.EmployeeDto;
import jakarta.transaction.SystemException;


public interface EmployeeService {

    EmployeeDto GetEmployeeByUserName(String userName) throws SystemException;
}
