package com.swp391.api.modules.course.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.course.dto.response.CourseSubmissionReadinessDtos;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
public class CourseSubmissionReadinessController {

    @GetMapping("/api/v1/expert/courses/{id}/submission-readiness")
    public CourseSubmissionReadinessDtos.Readiness get(@PathVariable Long id, Authentication actor) {
        throw new ApiNotImplementedException();
    }
}
