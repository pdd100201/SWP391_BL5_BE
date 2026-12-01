package com.swp391.api.modules.quiz.dto.request;

import jakarta.validation.constraints.*;
import java.util.List;

public record QuizAttemptAnswerRequest(@NotNull @Positive Long questionId,@NotNull @Size(max=4) List<@NotNull @Positive Long> optionIds) {}
