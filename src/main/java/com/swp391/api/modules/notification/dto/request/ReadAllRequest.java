package com.swp391.api.modules.notification.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ReadAllRequest(@NotNull @Positive Long throughId) {}
