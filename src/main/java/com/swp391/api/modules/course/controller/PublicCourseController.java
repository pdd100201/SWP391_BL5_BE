package com.swp391.api.modules.course.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.course.dto.response.CourseSummaryResponse;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/public/courses")
public class PublicCourseController {

    @GetMapping
    public List<CourseSummaryResponse> list(@org.springframework.web.bind.annotation.RequestParam(defaultValue="") String search,
        @org.springframework.web.bind.annotation.RequestParam(defaultValue="") String category,
        org.springframework.security.core.Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/{id}")
    public com.swp391.api.modules.course.dto.response.PublicCourseDetailResponse detail(@PathVariable Long id) {
        throw new ApiNotImplementedException();
    }
}
