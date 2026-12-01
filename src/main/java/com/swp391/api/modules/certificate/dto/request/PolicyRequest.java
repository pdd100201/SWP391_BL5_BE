package com.swp391.api.modules.certificate.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.util.List;

public record PolicyRequest(@NotNull Boolean enabled,@NotBlank @Size(max=160) String issuerName,
  @NotNull @Size(max=1000) List<@NotNull @Positive Long> quizIds,@NotNull @Min(0) Integer expectedVersion) {}
