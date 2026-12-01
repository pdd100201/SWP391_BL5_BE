package com.swp391.api.modules.quiz.dto.request;

import jakarta.validation.constraints.NotNull;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

public record StatusRequest(@NotNull Boolean active) {}
