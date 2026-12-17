package com.credit.emi.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmiRequest {

    @NotNull(message = "Loan amount is required")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "Loan amount must be greater than zero")
    private BigDecimal loanAmount;

    @NotNull(message = "Annual interest rate is required")
    @DecimalMin(value = "0.0",
            message = "Interest rate cannot be negative")
    private BigDecimal annualInterestRate;

    @NotNull(message = "Tenure is required")
    @Positive(message = "Tenure must be greater than zero")
    private Integer tenureMonth;

}
