package com.swp391.api.modules.course.dto.response;

import com.swp391.api.modules.course.dto.enums.CourseStatus;
import java.math.BigDecimal;

public record ExpertCourseResponse(Long id, String title, String description, String category,
        BigDecimal price, CourseStatus status, String rejectionReason, boolean editable, boolean deletable, Long thumbnailMediaId, String thumbnailUrl, BigDecimal displayPrice) {}
