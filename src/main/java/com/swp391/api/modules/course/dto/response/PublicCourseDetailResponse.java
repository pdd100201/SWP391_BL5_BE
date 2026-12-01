package com.swp391.api.modules.course.dto.response;

import java.math.BigDecimal;
import java.util.List;

public record PublicCourseDetailResponse(Long id, String title, String description, String category,
        BigDecimal price, String thumbnailUrl, String expertName, List<LessonOutline> lessons, long quizCount,
        List<CoursePackageResponse> packages) {
    public record LessonOutline(Long id, String title, Integer position) {}
}
