package com.swp391.api.modules.lesson.dto.request;

import jakarta.validation.constraints.*;

public record LessonRequest(
    @NotBlank(message="Tên bài học là bắt buộc") @Size(max=255) String title,
    @NotBlank(message="Nội dung bài học là bắt buộc") @Size(max=8000) String content,
    @NotNull @Min(value=1, message="Thứ tự phải từ 1 trở lên") Integer position,
    Boolean active,
    Long videoMediaId
) {}
