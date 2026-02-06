package com.example.testapis.Mapper;

import com.example.testapis.dto.RoleDto;
import com.example.testapis.model.Role;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RoleMapper {

    RoleMapper INSTANCE = Mappers.getMapper(RoleMapper.class);

    RoleDto toRoleDto(Role role);

    Role toRole(RoleDto roleDto);
}
