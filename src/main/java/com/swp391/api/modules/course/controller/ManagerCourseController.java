package com.swp391.api.modules.course.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.course.dto.response.ManagerCoursePage;
import com.swp391.api.modules.course.dto.response.ManagerCourseResponse;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/manager/courses")
public class ManagerCourseController {

    @GetMapping public ManagerCoursePage list(@RequestParam(defaultValue="") String search, @RequestParam(defaultValue="") String category,
    @RequestParam(required=false) String status, @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/{id}") public ManagerCourseResponse get(@PathVariable Long id) {
        throw new ApiNotImplementedException();
    }
}
