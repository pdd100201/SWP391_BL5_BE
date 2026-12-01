package com.swp391.api.modules.course.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.course.dto.request.ReasonRequest;
import com.swp391.api.modules.course.dto.response.CourseWorkflowResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
public class CourseModerationController {

    @PostMapping({"/api/v1/admin/courses/{id}/archive", "/api/v1/manager/courses/{id}/archive"})
    public CourseWorkflowResponse archive(@PathVariable Long id, @Valid @RequestBody ReasonRequest request, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @DeleteMapping({"/api/v1/admin/courses/{id}", "/api/v1/manager/courses/{id}"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, @Valid @RequestBody ReasonRequest request, Authentication actor) {
        throw new ApiNotImplementedException();
    }

}
