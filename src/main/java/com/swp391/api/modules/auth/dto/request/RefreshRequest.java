package com.swp391.api.modules.auth.dto.request;

import jakarta.validation.constraints.*;

public record RefreshRequest(@NotBlank String refreshToken) {}
