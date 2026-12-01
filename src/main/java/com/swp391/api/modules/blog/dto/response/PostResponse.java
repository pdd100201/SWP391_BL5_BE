package com.swp391.api.modules.blog.dto.response;

import java.time.Instant;

public record PostResponse(Long id, String title, String category, String thumbnailUrl, String summary,
                           String authorName, Instant createdAt, Instant updatedAt) {}
