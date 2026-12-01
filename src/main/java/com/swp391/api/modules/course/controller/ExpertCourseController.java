package com.swp391.api.modules.course.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.course.dto.enums.CourseStatus;
import com.swp391.api.modules.course.dto.request.CourseRequest;
import com.swp391.api.modules.course.dto.response.ExpertCoursePage;
import com.swp391.api.modules.course.dto.response.ExpertCourseResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/expert/courses")
public class ExpertCourseController {

    @GetMapping public ExpertCoursePage list(Authentication actor, @RequestParam(defaultValue="") String search,
    @RequestParam(defaultValue="") String category, @RequestParam(required=false) CourseStatus status,
    @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/{id}") public ExpertCourseResponse get(@PathVariable Long id, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED) public ExpertCourseResponse create(@Valid @RequestBody CourseRequest request, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/{id}") public ExpertCourseResponse update(@PathVariable Long id, @Valid @RequestBody CourseRequest request, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id, Authentication actor) {
        throw new ApiNotImplementedException();
    }
}
