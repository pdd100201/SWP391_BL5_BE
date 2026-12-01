package com.swp391.api.modules.registration.dto.response;

import com.swp391.api.modules.course.dto.enums.PackageDuration;
import com.swp391.api.modules.registration.dto.enums.RegistrationStatus;
import java.math.BigDecimal;
import java.time.Instant;

public record StudentRegistrationResponse(Long id,Long courseId,String courseTitle,Long packageId,String packageName,
        PackageDuration packageDuration,Integer durationMonths,boolean lifetime,BigDecimal originalPrice,
        BigDecimal discountPercent,BigDecimal discountAmount,BigDecimal amount,String currency,
        RegistrationStatus status,Instant createdAt,Instant validFrom,Instant validUntil,
        String fullName,String email,String phone,boolean reused,boolean paymentPending) {}
