package com.swp391.api.modules.quiz.dto.response;

import java.util.List;

public record QuestionResponse(Long id, Long courseId, String content, String type, String explanation,
    boolean active, Long imageMediaId, String imageUrl, List<Option> options, Long lessonId) {
    public record Option(Long id, String content, boolean correct) {}

}
