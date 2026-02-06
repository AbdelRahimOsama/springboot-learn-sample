package com.example.testapis.service.Security;

import com.example.testapis.dto.EmployeeDto;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.stream.Collectors;

public class CustomeUserDetails implements UserDetails {

    private EmployeeDto employeeDto;

    public CustomeUserDetails(EmployeeDto employeeDto) {
        this.employeeDto = employeeDto;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return employeeDto.getRoleDtos().stream().map(roleDto ->
                new SimpleGrantedAuthority("ROLE_"+roleDto.getRoleName())).collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return "{noop}"+employeeDto.getPassword();
    }

    @Override
    public String getUsername() {
        return employeeDto.getUsername();
    }
}
