package com.example.testapis.Mapper;

import com.example.testapis.dto.EmployeeDto;
import com.example.testapis.model.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;


@Mapper
public interface EmployeeMapper {

    EmployeeMapper INSTANCE = Mappers.getMapper(EmployeeMapper.class);

    @Mapping(source = "roles",target ="roleDtos")
    EmployeeDto toEmployeeDto(Employee employee);

    @Mapping(source = "roleDtos",target ="roles")
    Employee toEmployee(EmployeeDto employeeDto);

}
