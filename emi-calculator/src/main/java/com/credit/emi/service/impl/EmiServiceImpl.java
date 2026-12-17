package com.credit.emi.service.impl;

import com.credit.emi.dto.EmiRequest;
import com.credit.emi.dto.EmiResponse;
import com.credit.emi.service.EmiService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

@Service
public class EmiServiceImpl implements EmiService {
    @Override
    public EmiResponse emiCalculator(EmiRequest request) {
        BigDecimal principal = request.getLoanAmount();

        BigDecimal annualInterestRate =
                request.getAnnualInterestRate();

        int tenureMonths = request.getTenureMonth();

        BigDecimal monthlyRate = annualInterestRate.divide(
                BigDecimal.valueOf(1200),
                MathContext.DECIMAL128
        );

        BigDecimal emi;

        if (monthlyRate.compareTo(BigDecimal.ZERO) == 0) {

            emi = principal.divide(
                    BigDecimal.valueOf(tenureMonths),
                    2,
                    RoundingMode.HALF_UP
            );

        } else {

            BigDecimal onePlusRate =
                    BigDecimal.ONE.add(monthlyRate);

            BigDecimal power = onePlusRate.pow(
                    tenureMonths,
                    MathContext.DECIMAL128
            );

            BigDecimal numerator =
                    principal.multiply(monthlyRate).multiply(power);

            BigDecimal denominator =
                    power.subtract(BigDecimal.ONE);

            emi = numerator.divide(
                    denominator,
                    2,
                    RoundingMode.HALF_UP
            );
        }

        BigDecimal totalPayment = emi.multiply(
                BigDecimal.valueOf(tenureMonths)
        ).setScale(2, RoundingMode.HALF_UP);

        BigDecimal totalInterest = totalPayment.subtract(principal)
                .setScale(2, RoundingMode.HALF_UP);

        return new EmiResponse(emi, totalPayment, totalInterest);
    }
}
