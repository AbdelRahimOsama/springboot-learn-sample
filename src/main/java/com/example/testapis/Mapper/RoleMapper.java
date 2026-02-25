package com.example.testapis.Mapper;

import com.example.testapis.dto.RoleDto;
import com.example.testapis.model.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RoleMapper {

    RoleMapper INSTANCE = Mappers.getMapper(RoleMapper.class);

    @Mapping(source = "employee",target ="employeeDto")
    RoleDto toRoleDto(Role role);

    @Mapping(source = "employeeDto",target ="employee")
    Role toRole(RoleDto roleDto);
}
