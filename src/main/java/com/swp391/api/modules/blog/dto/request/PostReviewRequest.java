package com.swp391.api.modules.blog.dto.request;

import jakarta.validation.constraints.NotNull;

public record PostReviewRequest(@NotNull Decision decision) {
    public enum Decision { APPROVE, REJECT }
}
