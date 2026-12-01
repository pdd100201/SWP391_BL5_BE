package com.swp391.api.modules.blog.dto.response;

import com.swp391.api.modules.blog.dto.enums.CommentStatus;
import java.time.Instant;

public record CommentResponse(Long id, Long postId, String postTitle, String authorName, String avatarUrl,
    String content, CommentStatus status, Instant createdAt, Instant updatedAt, boolean canEdit, boolean canDelete) {}
