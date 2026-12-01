package com.swp391.api.modules.lesson.dto.request;

import jakarta.validation.constraints.*;
import org.springframework.web.bind.annotation.*;

public record AnswerRequest(@NotBlank @Size(max=4000) String content) {}
