package com.swp391.api.modules.quiz.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.quiz.dto.request.QuizRequest;
import com.swp391.api.modules.quiz.dto.response.QuizQuestionPage;
import com.swp391.api.modules.quiz.dto.response.QuizResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/expert/courses/{courseId}/quizzes")
public class ExpertQuizController {

    @GetMapping("/question-bank") public QuizQuestionPage questions(@PathVariable Long courseId, Authentication actor,
    @RequestParam(defaultValue="") String search, @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size, @RequestParam(required=false) Long lessonId) {
        throw new ApiNotImplementedException();
    }

    @GetMapping public List<QuizResponse> list(@PathVariable Long courseId, Authentication a) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/{id}") public QuizResponse get(@PathVariable Long courseId, @PathVariable Long id, Authentication a) {
        throw new ApiNotImplementedException();
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED) public QuizResponse create(@PathVariable Long courseId, @Valid @RequestBody QuizRequest r, Authentication a) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/{id}") public QuizResponse update(@PathVariable Long courseId, @PathVariable Long id, @Valid @RequestBody QuizRequest r, Authentication a) {
        throw new ApiNotImplementedException();
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long courseId, @PathVariable Long id, Authentication a) {
        throw new ApiNotImplementedException();
    }
}
