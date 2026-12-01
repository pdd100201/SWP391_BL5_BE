package com.swp391.api.modules.lesson.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.lesson.dto.response.StudentLessonDtos;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/student/courses/{courseId}")
public class StudentLessonController {

    @GetMapping("/learning") public StudentLessonDtos.LearningCourse course(@PathVariable Long courseId,Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/lessons/{id}") public StudentLessonDtos.LearningCourse lesson(@PathVariable Long courseId,@PathVariable Long id,Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/lessons/{id}/complete") public StudentLessonDtos.LearningCourse complete(@PathVariable Long courseId,@PathVariable Long id,Authentication actor) {
        throw new ApiNotImplementedException();
    }
}
