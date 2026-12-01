package com.swp391.api.modules.quiz.dto.response;

import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

public record ExpertQuestionPage(List<QuestionResponse> content, long totalElements, int totalPages, int number) {}
