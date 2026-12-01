package com.swp391.api.modules.expertapplication.dto.request;

import jakarta.validation.constraints.*;
import java.util.*;
import org.springframework.data.domain.*;
import org.springframework.transaction.annotation.*;

public record ExpertApplicationRequest(@NotBlank @Size(min=3,max=200) String specialty,
    @Min(0) @Max(60) int experienceYears,
    @NotBlank @Size(min=20,max=4000) String experience,
    @NotBlank @Size(min=20,max=4000) String introduction,
    @Size(max=500) String portfolioUrl) {}
