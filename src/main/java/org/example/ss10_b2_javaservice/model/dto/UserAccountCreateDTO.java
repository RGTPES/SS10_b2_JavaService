package org.example.ss10_b2_javaservice.model.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserAccountCreateDTO {
    @NotNull(message = "user id can not null")
    private Long userId;

    @NotNull(message = "balance can not null")
    @DecimalMin(value = "0.0", message = "balance must be greater than or equal to 0")
    private Double balance;
}
