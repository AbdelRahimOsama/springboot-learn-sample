package com.example.testapis.controller.auth;

import com.example.testapis.controller.vm.TokenResponseVm;
import com.example.testapis.dto.EmployeeDto;
import com.example.testapis.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.transaction.SystemException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.net.URI;
@Tag(
        name="Auth-Controller",
        description = "Auth-Controller to create account and login and sign"
)
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Operation(
            summary = "sign up for create account",
            description = "sign up for create account with employeedto"
    )

    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "http status created"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "http status internal server error",
                    content = @Content(
                            schema = @Schema(implementation = SystemException.class)
                    )
            )
    })
    @PostMapping("/sign_up")
    public ResponseEntity<TokenResponseVm> signUp(@RequestBody @Valid EmployeeDto employeeDto) throws SystemException {
        authService.signUp(employeeDto);
        return ResponseEntity.created(URI.create("/auth/sign_up")).build();
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponseVm> login(@RequestBody @Valid EmployeeDto employeeDto) throws SystemException {
        return ResponseEntity.ok(authService.login(employeeDto));
    }


}
