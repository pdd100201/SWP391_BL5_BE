package com.swp391.api.modules.lesson.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.lesson.dto.request.CommentRequest;
import com.swp391.api.modules.lesson.dto.request.EditRequest;
import com.swp391.api.modules.lesson.dto.request.LikeRequest;
import com.swp391.api.modules.lesson.dto.response.LessonCommentDtos;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student/lessons/{lessonId}/comments")
public class LessonCommentController {

    @PutMapping("/{commentId}") public LessonCommentDtos.CommentView update(Authentication actor,
    @PathVariable Long lessonId,@PathVariable Long commentId,@Valid @RequestBody EditRequest body) {
        throw new ApiNotImplementedException();
    }

    @DeleteMapping("/{commentId}") @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    public void delete(Authentication actor,@PathVariable Long lessonId,@PathVariable Long commentId) {
        throw new ApiNotImplementedException();
    }

    @GetMapping public Page<LessonCommentDtos.CommentView> list(Authentication actor,@PathVariable Long lessonId,
    @RequestParam(required=false) Long parentId,@RequestParam(defaultValue="0") int page) {
        throw new ApiNotImplementedException();
    }

    @PostMapping public LessonCommentDtos.CommentView create(Authentication actor,@PathVariable Long lessonId,
    @Valid @RequestBody CommentRequest body) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/{commentId}/like") public LessonCommentDtos.CommentView like(Authentication actor,
    @PathVariable Long lessonId,@PathVariable Long commentId,@Valid @RequestBody LikeRequest body) {
        throw new ApiNotImplementedException();
    }
}
