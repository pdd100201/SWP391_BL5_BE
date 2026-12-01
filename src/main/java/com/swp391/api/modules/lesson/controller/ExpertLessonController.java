package com.swp391.api.modules.lesson.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.lesson.dto.request.LessonRequest;
import com.swp391.api.modules.lesson.dto.response.LessonResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/expert/courses/{courseId}/lessons")
public class ExpertLessonController {

    @GetMapping public List<LessonResponse> list(@PathVariable Long courseId, Authentication a) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/{id}") public LessonResponse get(@PathVariable Long courseId, @PathVariable Long id, Authentication a) {
        throw new ApiNotImplementedException();
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED) public LessonResponse create(@PathVariable Long courseId, @Valid @RequestBody LessonRequest r, Authentication a) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/{id}") public LessonResponse update(@PathVariable Long courseId, @PathVariable Long id, @Valid @RequestBody LessonRequest r, Authentication a) {
        throw new ApiNotImplementedException();
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long courseId, @PathVariable Long id, Authentication a) {
        throw new ApiNotImplementedException();
    }
}
