package com.example.testapis.service;

import com.example.testapis.dto.RoleDto;
import jakarta.transaction.SystemException;

public interface RoleService {
    void add_role(RoleDto roleDto) throws SystemException;
}
