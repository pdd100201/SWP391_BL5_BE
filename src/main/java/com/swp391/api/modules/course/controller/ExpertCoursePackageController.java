package com.swp391.api.modules.course.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.course.dto.request.CoursePackagesRequest;
import com.swp391.api.modules.course.dto.response.CoursePackageResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/expert/courses/{courseId}/packages")
public class ExpertCoursePackageController {

    @GetMapping public List<CoursePackageResponse> get(@PathVariable Long courseId, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PutMapping public List<CoursePackageResponse> update(@PathVariable Long courseId,Authentication actor,@Valid @RequestBody CoursePackagesRequest request) {
        throw new ApiNotImplementedException();
    }
}
