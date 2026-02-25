package com.example.testapis.Config;

import com.example.testapis.Helper.JwtToken;
import com.example.testapis.dto.EmployeeDto;
import com.example.testapis.service.EmployeeService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Duration;
import java.util.Date;
import java.util.Objects;

@Component
public class TokenHandler {

    private String secret;

    private Duration time;

    private JwtBuilder jwtBuilder;

    private JwtParser jwtParser;

    @Autowired
    private EmployeeService employeeService;

    public TokenHandler(JwtToken jwtToken) {
        this.secret = jwtToken.getSecret();
        this.time = jwtToken.getTime();
        Key key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        jwtBuilder = Jwts.builder().signWith(key);
        jwtParser = Jwts.parserBuilder().setSigningKey(key).build();

    }

    public String generateToken(EmployeeDto  employeeDto) {
        Date issuedate = new Date();
        Date expirationDate = Date.from(issuedate.toInstant().plus(time));

        return Jwts.builder()
                .setSubject(employeeDto.getUsername())
                .setIssuedAt(issuedate)
                .setExpiration(expirationDate)
                .claim("roles", employeeDto.getRoleDtos())
                .signWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)))
                .compact();
    }

    public EmployeeDto validateToken(String token) {
        try {
            if (jwtParser.isSigned(token)) {
                Claims claims = jwtParser.parseClaimsJws(token).getBody();
                String userName = claims.getSubject();
                Date issuedate = claims.getIssuedAt();
                Date expirationDate = claims.getExpiration();
                EmployeeDto employeeDto = employeeService.getEmployeeByUserName(userName);

                if( Objects.nonNull(employeeDto) && expirationDate.after(new Date())
                        && issuedate.before(expirationDate))
                    return employeeDto;
            }
        }catch (SystemException e){
            throw new RuntimeException(e);
        }
        return null;
    }
}
