package com.swp391.api.modules.quiz.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;

public record QuizAttemptSubmissionRequest(@NotNull @Size(max=500) @Valid List<QuizAttemptAnswerRequest> answers) {}
