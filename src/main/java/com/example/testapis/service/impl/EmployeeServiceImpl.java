package com.example.testapis.service.impl;

import com.example.testapis.Enums.RoleEnum;
import com.example.testapis.Mapper.EmployeeMapper;
import com.example.testapis.dto.EmployeeDto;
import com.example.testapis.dto.RoleDto;
import com.example.testapis.model.Employee;
import com.example.testapis.repo.EmployeeRepo;
import com.example.testapis.service.EmployeeService;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;

    @Override
    public EmployeeDto getEmployeeByUserName(String userName) throws SystemException {
        if(userName == null || userName.isBlank()){
            throw new SystemException("user name must be not null");
        }
        Optional<Employee> employee = employeeRepo.findByUsername(userName);
        if (!employee.isPresent()) {
            throw new SystemException("username not exist");
        }
        return EmployeeMapper.INSTANCE.toEmployeeDto(employee.get());
    }

    @Override
    public EmployeeDto addEmployee(EmployeeDto employeeDto) throws SystemException {
        Optional<Employee> employee = employeeRepo.findByUsername(employeeDto.getUsername());
        if(employee.isPresent()){
            throw new SystemException("username already exist with username");
        }
        RoleDto roledto = new RoleDto();
        roledto.setRoleName(RoleEnum.USER.getRoleName());
        roledto.setEmployeeDto(employeeDto);
        employeeDto.setRoleDtos(List.of(roledto));
        Employee employee1 = EmployeeMapper.INSTANCE.toEmployee(employeeDto);
        employee1.getRoles().forEach(role -> role.setEmployee(employee1));
        Employee employeeSave = employeeRepo.save(employee1);
        return EmployeeMapper.INSTANCE.toEmployeeDto(employeeSave);
    }

}
