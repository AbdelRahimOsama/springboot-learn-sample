package com.example.testapis.Config.Filter;

import com.example.testapis.Config.SecurityConfig;
import com.example.testapis.Config.TokenHandler;
import com.example.testapis.dto.EmployeeDto;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
public class AuthFilter extends OncePerRequestFilter {

    @Autowired
    private TokenHandler tokenHandler;

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {

        return checkPath(request.getRequestURI(), SecurityConfig.PUBLIC_APIS);
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = request.getHeader("Authorization");
        if(Objects.isNull(token) || !token.startsWith("Bearer ")) {
            response.reset();
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        token = token.substring(7);

        EmployeeDto employeeDto = tokenHandler.validateToken(token);
        if(Objects.isNull(employeeDto)) {
            response.reset();
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        List<GrantedAuthority> roles = employeeDto.getRoleDtos().stream().map(roleDto ->
                new SimpleGrantedAuthority("ROLE_"+roleDto.getRoleName())).collect(Collectors.toList());

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(employeeDto, employeeDto.getPassword(), roles);

        SecurityContextHolder.getContext().setAuthentication(authentication);
        filterChain.doFilter(request, response);
    }
    private boolean checkPath(String originalpath,String[] publicpaths){
        String[] newpath = originalpath.split("/");
        String finalpath = "/"+newpath[1] +"/**" ;
        return Arrays.asList(publicpaths).contains(finalpath);
    }
}
