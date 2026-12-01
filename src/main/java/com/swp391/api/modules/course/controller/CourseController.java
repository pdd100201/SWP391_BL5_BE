package com.swp391.api.modules.course.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.course.dto.request.RejectCourseRequest;
import com.swp391.api.modules.course.dto.response.CourseWorkflowResponse;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {

    @PostMapping("/api/v1/expert/courses/{id}/submit")
    public CourseWorkflowResponse submit(@PathVariable Long id, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/api/v1/expert/courses/{id}/resubmit")
    public CourseWorkflowResponse resubmit(@PathVariable Long id, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/api/v1/manager/courses/{id}/approve")
    public CourseWorkflowResponse approve(@PathVariable Long id, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/api/v1/manager/courses/{id}/reject")
    public CourseWorkflowResponse reject(@PathVariable Long id, @jakarta.validation.Valid @RequestBody RejectCourseRequest request, Authentication actor) {
        throw new ApiNotImplementedException();
    }

}
