package com.swp391.api.modules.course.dto.request;

import jakarta.validation.constraints.*;
import org.springframework.web.bind.annotation.*;

public record ReasonRequest(@NotBlank(message="Lý do là bắt buộc") @Size(max=255, message="Lý do tối đa 255 ký tự") String reason) {}
