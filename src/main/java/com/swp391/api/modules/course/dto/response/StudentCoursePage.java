package com.swp391.api.modules.course.dto.response;

import java.util.List;

public record StudentCoursePage(List<StudentCourseResponse> content, int page, int size, long totalElements, int totalPages) {}
