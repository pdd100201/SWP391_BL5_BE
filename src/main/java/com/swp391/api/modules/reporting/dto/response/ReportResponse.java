package com.swp391.api.modules.reporting.dto.response;

import com.swp391.api.modules.reporting.dto.enums.ReportKind;
import java.math.BigDecimal;

public record ReportResponse(ReportKind kind, ManagementPage<ReportRow> records, BigDecimal totalAmount) {}
