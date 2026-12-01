package com.swp391.api.modules.expertapplication.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record Decision(@NotNull Boolean approve,@Size(max=2000) String reason) {}
