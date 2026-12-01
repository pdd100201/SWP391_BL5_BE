package com.swp391.api.modules.reporting.dto.response;

import com.swp391.api.modules.payment.dto.enums.PaymentStatus;
import java.math.BigDecimal;
import java.time.Instant;

public record TransactionResponse(Long id, Long paymentId, BigDecimal amount, String type,
        String provider, String providerReference, PaymentStatus status, Instant createdAt,
        RegistrationResponse registration) {}
