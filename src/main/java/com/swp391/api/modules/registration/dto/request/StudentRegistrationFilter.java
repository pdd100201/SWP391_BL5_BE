package com.swp391.api.modules.registration.dto.request;

import com.swp391.api.modules.course.dto.enums.PackageDuration;
import com.swp391.api.modules.registration.dto.enums.RegistrationStatus;
import java.math.BigDecimal;

public record StudentRegistrationFilter(String q, RegistrationStatus status, PackageDuration packageDuration,
                                        BigDecimal minAmount, BigDecimal maxAmount) {}
