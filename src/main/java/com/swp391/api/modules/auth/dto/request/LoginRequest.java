package com.swp391.api.modules.auth.dto.request;

import jakarta.validation.constraints.*;

public record LoginRequest(@Email @NotBlank String email, @NotBlank @Size(max=72) String password) {}
