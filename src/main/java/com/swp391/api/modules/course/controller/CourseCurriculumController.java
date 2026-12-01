package com.swp391.api.modules.course.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.course.dto.request.OrderRequest;
import com.swp391.api.modules.course.dto.response.CourseCurriculumDtos;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/expert/courses/{courseId}/curriculum")
public class CourseCurriculumController {

    @GetMapping public CourseCurriculumDtos.Outline read(@PathVariable Long courseId,Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/order") public CourseCurriculumDtos.Outline reorder(@PathVariable Long courseId,Authentication actor,@Valid @RequestBody OrderRequest request) {
        throw new ApiNotImplementedException();
    }
}
