package com.swp391.api.modules.course.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.web.bind.annotation.*;

public record RestoreRequest(
    @NotBlank(message = "Lý do khôi phục là bắt buộc")
    @Size(max = 255, message = "Lý do khôi phục tối đa 255 ký tự") String reason) {}
