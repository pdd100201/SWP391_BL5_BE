package com.swp391.api.modules.quiz.dto.response;

import java.util.*;

public final class CourseQuizDtos {
    private CourseQuizDtos() {}

    public record Item(Long questionId, Integer position, Integer points, QuestionResponse question) {}

    public record Assessment(Long id, Long lessonId, String title, Integer durationMinutes, Integer passRate,
    Integer maxAttempts, boolean active, boolean retained, List<Item> questions) {}
}
