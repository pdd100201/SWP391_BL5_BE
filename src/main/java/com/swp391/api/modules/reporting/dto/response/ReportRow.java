package com.swp391.api.modules.reporting.dto.response;

import java.math.BigDecimal;
import java.time.Instant;

public record ReportRow(Long id, String courseTitle, String status, Long count,
        BigDecimal amount, String studentName, String studentEmail, Instant createdAt, boolean demo) {}
