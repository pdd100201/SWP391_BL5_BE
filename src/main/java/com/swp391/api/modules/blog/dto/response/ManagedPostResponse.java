package com.swp391.api.modules.blog.dto.response;

import com.swp391.api.modules.blog.dto.enums.PostStatus;

public record ManagedPostResponse(PostResponse post, String content, boolean published, PostStatus status) {}
