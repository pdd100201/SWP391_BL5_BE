package com.swp391.api.modules.quiz.dto.response;

import com.swp391.api.modules.course.dto.enums.CourseStatus;

public record QuizListItem(Long id, Long courseId, String courseTitle, String category, CourseStatus courseStatus,
    String title, long questionCount, Integer durationMinutes, Integer passRate, Integer maxAttempts,
    boolean active, boolean retained) {}
