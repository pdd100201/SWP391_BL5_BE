package com.swp391.api.modules.quiz.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.quiz.dto.request.QuizAttemptAnswerRequest;
import com.swp391.api.modules.quiz.dto.request.QuizAttemptSubmissionRequest;
import com.swp391.api.modules.quiz.dto.response.StudentQuizDtos.*;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/student")
public class StudentQuizController {

    @GetMapping("/quizzes/{id}") public Info info(@PathVariable Long id,Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/quizzes/{id}/attempts") public Attempt start(@PathVariable Long id,Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/quiz-attempts/{id}") public Attempt attempt(@PathVariable Long id,Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/quiz-attempts/{id}/answers") public Attempt answer(@PathVariable Long id,Authentication actor,@Valid @RequestBody QuizAttemptAnswerRequest answer) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/quiz-attempts/{id}/submit") public Result submit(@PathVariable Long id,Authentication actor,@Valid @RequestBody QuizAttemptSubmissionRequest body) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/quiz-attempts/{id}/result") public Result result(@PathVariable Long id,Authentication actor) {
        throw new ApiNotImplementedException();
    }
}
