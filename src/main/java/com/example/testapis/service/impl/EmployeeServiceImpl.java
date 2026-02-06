package com.example.testapis.service.impl;

import com.example.testapis.Mapper.EmployeeMapper;
import com.example.testapis.dto.EmployeeDto;
import com.example.testapis.dto.Exception.IdMustNull;
import com.example.testapis.model.Employee;
import com.example.testapis.repo.EmployeeRepo;
import com.example.testapis.service.EmployeeService;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    @Override
    public EmployeeDto GetEmployeeByUserName(String userName) throws SystemException {
        if(userName == null || userName.isBlank()){
            throw new SystemException("user name must be not null");
        }
        Optional<Employee> employee = employeeRepo.findByUsername(userName);
        if (!employee.isPresent()) {
            throw new SystemException("username not exist");
        }
        return EmployeeMapper.INSTANCE.toEmployeeDto(employee.get());
    }
}
