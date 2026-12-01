package com.swp391.api.modules.course.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.course.dto.request.CourseAnnouncementRequest;
import com.swp391.api.modules.course.dto.response.CourseAnnouncementDtos;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/expert/courses/{courseId}/announcements")
public class CourseAnnouncementController {

    @GetMapping public Page<CourseAnnouncementDtos.View> history(Authentication actor,@PathVariable Long courseId,@RequestParam(defaultValue="0") int page) {
        throw new ApiNotImplementedException();
    }

    @PostMapping public CourseAnnouncementDtos.View create(Authentication actor,@PathVariable Long courseId,@Valid @RequestBody CourseAnnouncementRequest request) {
        throw new ApiNotImplementedException();
    }
}
