package com.example.testapis.Config;

import com.example.testapis.dto.EmployeeDto;
import com.example.testapis.service.EmployeeService;
import jakarta.transaction.SystemException;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

//@Component
public class CustomAuthProvider //implements AuthenticationProvider {
{
//    @Autowired
//    private EmployeeService employeeService;
//    @Override
//    public @Nullable Authentication authenticate(@NonNull Authentication authentication) throws AuthenticationException {
//
//        try {
//            String username = authentication.getPrincipal().toString();
//
//            String password = authentication.getCredentials().toString();
//
//            EmployeeDto employeeDto = employeeService.getEmployeeByUserName(username);
//            if(Objects.isNull(employeeDto)) {
//                throw new SecurityException("account not exist with user-name "+username);
//            }
//
//            if(!password.equals(employeeDto.getPassword())) {
//                throw new SecurityException("Invalid password");
//            }
//            List<GrantedAuthority> roles = employeeDto.getRoleDtos().stream().map(roleDto ->
//                    new SimpleGrantedAuthority("ROLE_"+roleDto.getRoleName())).collect(Collectors.toList());
//
//            return  new UsernamePasswordAuthenticationToken(employeeDto,password,roles);
//        } catch (SystemException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @Override
//    public boolean supports(@NonNull Class<?> authentication) {
//        return authentication.equals(UsernamePasswordAuthenticationToken.class);
//    }

}
