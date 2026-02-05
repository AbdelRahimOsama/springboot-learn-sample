package com.example.testapis.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccountDto {

    private Long specida;

    @NotBlank(message = "invalid.name")
    private String name;

    @Pattern(
            regexp = "^01[0-2,5]{1}[0-9]{8}$",
            message = "invalid.phone"
    )
    private String phone;

    private String address;
    //@Email
    //private String email;

    //@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    private Long sizename;

}
