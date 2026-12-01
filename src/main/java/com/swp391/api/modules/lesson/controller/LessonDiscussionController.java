package com.swp391.api.modules.lesson.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.lesson.dto.request.AnswerRequest;
import com.swp391.api.modules.lesson.dto.request.QuestionRequest;
import com.swp391.api.modules.lesson.dto.request.ResolveRequest;
import com.swp391.api.modules.lesson.dto.request.VisibilityRequest;
import com.swp391.api.modules.lesson.dto.response.LessonDiscussionDtos;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/discussions")
public class LessonDiscussionController {

    @GetMapping public Page<LessonDiscussionDtos.QuestionView> list(Authentication actor,@RequestParam(required=false) Long lessonId,@RequestParam(defaultValue="") String search,@RequestParam(defaultValue="all") String state,@RequestParam(defaultValue="0") int page) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/{id}") public LessonDiscussionDtos.Detail detail(Authentication actor,@PathVariable Long id,@RequestParam(defaultValue="0") int page) {
        throw new ApiNotImplementedException();
    }

    @PostMapping public LessonDiscussionDtos.QuestionView create(Authentication actor,@Valid @RequestBody QuestionRequest body) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/{id}/answers") public LessonDiscussionDtos.AnswerView reply(Authentication actor,@PathVariable Long id,@Valid @RequestBody AnswerRequest body) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/{id}/resolution") public void resolve(Authentication actor,@PathVariable Long id,@Valid @RequestBody ResolveRequest body) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/{id}/visibility") public void hide(Authentication actor,@PathVariable Long id,@Valid @RequestBody VisibilityRequest body) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/{id}/answers/{answerId}/visibility") public void hideAnswer(Authentication actor,@PathVariable Long id,@PathVariable Long answerId,@Valid @RequestBody VisibilityRequest body) {
        throw new ApiNotImplementedException();
    }
}
