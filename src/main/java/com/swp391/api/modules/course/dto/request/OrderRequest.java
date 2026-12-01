package com.swp391.api.modules.course.dto.request;

import jakarta.validation.constraints.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;

public record OrderRequest(@NotNull @Size(max=10000) List<@NotNull @Positive Long> lessonIds,@NotNull @Size(max=10000) List<@NotNull @Positive Long> expectedLessonIds) {}
