package com.swp391.api.modules.course.dto.response;

import com.swp391.api.modules.course.dto.enums.PackageDuration;
import java.math.*;

public record CoursePackageResponse(Long id, PackageDuration duration, String name, Integer durationMonths,
        boolean lifetime, BigDecimal price, BigDecimal discountPercent, BigDecimal discountAmount,
        BigDecimal finalPrice, boolean active) {}
