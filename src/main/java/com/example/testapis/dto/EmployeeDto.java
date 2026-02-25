package com.example.testapis.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Schema(
        name = "Employee",
        description = "Schema to hold employee data info"
)
public class EmployeeDto {

    private Long id;

    @Schema(
            description = "user name of employee and must be unique",
            example = "errasoft"
    )
    private String username;

    @Schema(
            description = "password of employee",
            example = "eraasoft@123"
    )
    private String password;

    @Schema(
            name = "roles"
    )
    private List<RoleDto> roleDtos;

}
