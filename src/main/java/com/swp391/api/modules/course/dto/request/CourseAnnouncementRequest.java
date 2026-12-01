package com.swp391.api.modules.course.dto.request;

import jakarta.validation.constraints.*;
import org.springframework.web.bind.annotation.*;

public record CourseAnnouncementRequest(
    @NotBlank @Pattern(regexp="[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}") String requestKey,
    @NotBlank @Size(max=200) String title,@NotBlank @Size(max=1000) String message) {}
