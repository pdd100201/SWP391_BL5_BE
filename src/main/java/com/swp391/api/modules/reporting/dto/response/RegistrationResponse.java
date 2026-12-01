package com.swp391.api.modules.reporting.dto.response;

import com.swp391.api.modules.registration.dto.enums.RegistrationStatus;
import java.math.BigDecimal;
import java.time.Instant;

public record RegistrationResponse(Long id, Long studentId, String studentName, String studentEmail,
        Long courseId, String courseTitle, RegistrationStatus status, String packageName,
        BigDecimal originalPrice, BigDecimal discount, BigDecimal amount, Integer validityDays,
        Instant createdAt, Instant validFrom, Instant validUntil, String note, Integer validityMonths, Boolean lifetime) {}
