package com.swp391.api.modules.course.dto.request;

public record RejectCourseRequest(@jakarta.validation.constraints.NotBlank(message="Lý do từ chối là bắt buộc") @jakarta.validation.constraints.Size(max=255, message="Lý do từ chối tối đa 255 ký tự") String reason) {}
