package com.swp391.api.modules.course.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.course.dto.request.RestoreRequest;
import com.swp391.api.modules.course.dto.response.CourseWorkflowResponse;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
public class CourseRestorationController {

    @PostMapping({"/api/v1/admin/courses/{id}/restore", "/api/v1/manager/courses/{id}/restore"})
    public CourseWorkflowResponse restore(@PathVariable Long id, @Valid @RequestBody RestoreRequest request,
                                          Authentication actor) {
        throw new ApiNotImplementedException();
    }

}
