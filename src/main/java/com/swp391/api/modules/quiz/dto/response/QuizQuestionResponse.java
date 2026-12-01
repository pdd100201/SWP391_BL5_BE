package com.swp391.api.modules.quiz.dto.response;

public record QuizQuestionResponse(Long questionId, String content, Integer position, Integer points) {}
