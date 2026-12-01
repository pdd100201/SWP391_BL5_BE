package com.swp391.api.modules.quiz.dto.response;

import java.util.List;

public record QuizResponse(
    Long id,
    Long courseId,
    Long lessonId,
    String title,
    Integer durationMinutes,
    Integer passRate,
    Integer maxAttempts,
    boolean active,
    List<QuizQuestionResponse> questions
) {}
