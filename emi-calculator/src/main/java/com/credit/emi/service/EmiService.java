package com.credit.emi.service;

import com.credit.emi.dto.EmiRequest;
import com.credit.emi.dto.EmiResponse;
import org.springframework.stereotype.Repository;

@Repository
public interface EmiService {
    EmiResponse emiCalculator(EmiRequest request);
}
