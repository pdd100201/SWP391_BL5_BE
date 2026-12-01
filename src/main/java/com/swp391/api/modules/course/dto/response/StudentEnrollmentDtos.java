package com.swp391.api.modules.course.dto.response;

import com.swp391.api.modules.registration.dto.enums.RegistrationStatus;
import java.time.Instant;
import org.springframework.data.domain.*;

public final class StudentEnrollmentDtos {
    private StudentEnrollmentDtos() {}

    public record Enrollment(boolean hasAccess, Long registrationId, String packageName,
    RegistrationStatus status, Instant validUntil, boolean lifetime) {}
}
