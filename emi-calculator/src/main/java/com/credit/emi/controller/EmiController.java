package com.credit.emi.controller;

import com.credit.emi.dto.EmiRequest;
import com.credit.emi.dto.EmiResponse;
import com.credit.emi.service.EmiService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/emi")
public class EmiController {
    private final EmiService emiService;

    public EmiController(EmiService emiService) {
        this.emiService = emiService;
    }

    @PostMapping("/calculate")
    public ResponseEntity<EmiResponse> calculateEmi(
            @Valid @RequestBody EmiRequest request) {

        EmiResponse response = emiService.emiCalculator(request);

        return ResponseEntity.ok(response);
    }
}
