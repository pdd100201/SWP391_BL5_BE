package com.swp391.api.modules.reporting.dto.response;

import java.math.BigDecimal;
import java.time.Instant;

public record DashboardRegistration(Long id, String studentName, String studentEmail,
        String courseTitle, String packageName, BigDecimal amount, String status, Instant createdAt) {}
