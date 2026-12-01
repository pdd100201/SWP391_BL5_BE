package com.swp391.api.modules.lesson.dto.request;

import jakarta.validation.constraints.*;
import org.springframework.web.bind.annotation.*;

public record CommentRequest(@NotBlank @Size(max=2000) String content,@Positive Long parentId) {}
