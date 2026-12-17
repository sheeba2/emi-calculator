package com.credit.emi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class EmiResponse {

    private BigDecimal monthlyEmi;
    private BigDecimal totalPayment;
    private BigDecimal totalInterest;
}
