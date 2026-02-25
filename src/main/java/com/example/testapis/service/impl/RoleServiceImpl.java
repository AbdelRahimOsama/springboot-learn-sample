package com.example.testapis.service.impl;

import com.example.testapis.Config.TokenHandler;
import com.example.testapis.Mapper.RoleMapper;
import com.example.testapis.dto.RoleDto;
import com.example.testapis.repo.RoleRepo;
import com.example.testapis.service.RoleService;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepo roleRepo;

    @Override
    public void add_role(RoleDto roleDto) throws SystemException {
        if(Objects.isNull(roleDto.getId())){
            throw new SystemException("id must be null");
        }
        roleRepo.save(RoleMapper.INSTANCE.toRole(roleDto));
    }
}
