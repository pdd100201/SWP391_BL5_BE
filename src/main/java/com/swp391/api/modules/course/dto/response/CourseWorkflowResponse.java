package com.swp391.api.modules.course.dto.response;

import com.swp391.api.modules.course.dto.enums.CourseStatus;

public record CourseWorkflowResponse(Long id, String title, CourseStatus status, String rejectionReason) {}
