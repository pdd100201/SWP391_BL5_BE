package com.swp391.api.modules.course.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.course.dto.response.ExpertStudentDtos;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/expert/courses/{courseId}/students")
public class ExpertStudentController {

    @GetMapping public ExpertStudentDtos.StudentPage list(@PathVariable Long courseId,Authentication actor,
    @RequestParam(defaultValue="") String search,@RequestParam(defaultValue="") String access,@RequestParam(defaultValue="") String learning,
    @RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="10") int size) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/{studentId}") public ExpertStudentDtos.Detail detail(@PathVariable Long courseId,@PathVariable Long studentId,Authentication actor) {
        throw new ApiNotImplementedException();
    }
}
