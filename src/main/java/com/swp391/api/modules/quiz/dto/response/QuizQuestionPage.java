package com.swp391.api.modules.quiz.dto.response;

import java.util.List;
import org.springframework.web.bind.annotation.*;

public record QuizQuestionPage(List<QuestionChoice> content, long totalElements, int totalPages, int number) {}
