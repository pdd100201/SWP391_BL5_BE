package com.swp391.api.modules.auth.dto.request;

import jakarta.validation.constraints.*;

public record ForgotPasswordRequest(@Email @NotBlank String email) {}
