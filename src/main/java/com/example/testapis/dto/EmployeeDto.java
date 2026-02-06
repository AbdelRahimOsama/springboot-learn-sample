package com.example.testapis.dto;


import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class EmployeeDto {

    private Long id;

    private String username;

    private String password;

    private List<RoleDto> roleDtos;

}
