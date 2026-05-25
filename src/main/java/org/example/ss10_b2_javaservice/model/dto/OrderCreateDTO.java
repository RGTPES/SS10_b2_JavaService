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
public class OrderCreateDTO {
    @NotNull(message = "user id can not null")
    private Long userId;

    @NotNull(message = "total amount can not null")
    @DecimalMin(value = "0.0", inclusive = false, message = "total amount must be greater than 0")
    private Double totalAmount;
}
