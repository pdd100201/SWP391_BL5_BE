package com.swp391.api.modules.course.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.course.dto.response.ManagerCoursePage;
import org.springframework.web.bind.annotation.*;

@RestController
public class AdminArchivedCourseController {

    @GetMapping("/api/v1/admin/courses")
    public ManagerCoursePage published(@RequestParam(defaultValue = "0") int page) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/api/v1/admin/courses/archived")
    public ManagerCoursePage list(@RequestParam(defaultValue = "0") int page) {
        throw new ApiNotImplementedException();
    }
}
