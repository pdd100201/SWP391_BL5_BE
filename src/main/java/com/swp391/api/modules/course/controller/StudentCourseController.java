package com.swp391.api.modules.course.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.course.dto.response.StudentCoursePage;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/student/courses")
public class StudentCourseController {

    @GetMapping("/{id}/enrollment") public com.swp391.api.modules.course.dto.response.StudentEnrollmentDtos.Enrollment enrollment(@PathVariable Long id, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @GetMapping public StudentCoursePage list(Authentication actor, @RequestParam(defaultValue = "") String q,
    @RequestParam(defaultValue = "newest") String sort, @RequestParam(defaultValue = "0") int page,
    @RequestParam(defaultValue = "12") int size) {
        throw new ApiNotImplementedException();
    }
}
