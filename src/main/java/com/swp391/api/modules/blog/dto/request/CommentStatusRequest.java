package com.swp391.api.modules.blog.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CommentStatusRequest(@NotBlank @Pattern(regexp="VISIBLE|HIDDEN|DISABLED", message="Trạng thái bình luận không hợp lệ.") String status) {}
