package org.example.ss10_b2_javaservice.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserCreateDTO {
    @NotBlank(message = "username can not blank")
    private String username;

    @NotBlank(message = "email can not blank")
    @Email(message = "email invalid")
    private String email;
}
