package com.swp391.api.modules.reporting.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.payment.dto.enums.PaymentStatus;
import com.swp391.api.modules.registration.dto.enums.RegistrationStatus;
import com.swp391.api.modules.reporting.dto.response.ManagementPage;
import com.swp391.api.modules.reporting.dto.response.RegistrationResponse;
import com.swp391.api.modules.reporting.dto.response.TransactionResponse;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/v1/admin", "/api/v1/manager"})
public class ManagementReadController {

    @GetMapping("/registrations")
    public ManagementPage<RegistrationResponse> registrations(
            @RequestParam(required = false) String q, @RequestParam(required = false) Long courseId,
            @RequestParam(required = false) RegistrationStatus status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/registrations/{id}")
    public RegistrationResponse registration(@PathVariable Long id) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/transactions")
    public ManagementPage<TransactionResponse> transactions(
            @RequestParam(required = false) String q, @RequestParam(required = false) Long courseId,
            @RequestParam(required = false) PaymentStatus status, @RequestParam(required = false) String provider,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to,
            @RequestParam(required = false) BigDecimal minAmount, @RequestParam(required = false) BigDecimal maxAmount,
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/transactions/{id}")
    public TransactionResponse transaction(@PathVariable Long id) {
        throw new ApiNotImplementedException();
    }
}
