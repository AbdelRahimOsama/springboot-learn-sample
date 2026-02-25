package com.example.testapis.dto;

import com.example.testapis.model.Employee;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoleDto {

    private Long id;

    private String roleName;

    private EmployeeDto employeeDto;
}
