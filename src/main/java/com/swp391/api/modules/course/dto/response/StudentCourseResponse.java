package com.swp391.api.modules.course.dto.response;

import java.time.Instant;

public record StudentCourseResponse(Long registrationId, Long courseId, String title, String category,
        String expertName, String thumbnailUrl, String packageName, Instant validFrom, Instant validUntil,
        boolean lifetime, boolean available) {}
