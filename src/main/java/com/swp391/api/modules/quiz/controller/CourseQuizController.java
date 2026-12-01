package com.swp391.api.modules.quiz.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.quiz.dto.request.CourseQuizRequest;
import com.swp391.api.modules.quiz.dto.response.CourseQuizDtos;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/expert/courses/{courseId}/assessment")
public class CourseQuizController {

    @GetMapping public List<CourseQuizDtos.Assessment> list(@PathVariable Long courseId, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PutMapping public CourseQuizDtos.Assessment save(@PathVariable Long courseId,
    @Valid @RequestBody CourseQuizRequest input, Authentication actor) {
        throw new ApiNotImplementedException();
    }
}
