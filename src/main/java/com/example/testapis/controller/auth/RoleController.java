package com.example.testapis.controller.auth;


import com.example.testapis.dto.RoleDto;
import com.example.testapis.service.RoleService;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @PutMapping("/update_role")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> add_role(@RequestBody RoleDto roleDto) throws SystemException {
          roleService.add_role(roleDto);
          return ResponseEntity.ok().build();
    }
}
