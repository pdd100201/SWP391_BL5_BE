package com.swp391.api.modules.quiz.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.quiz.dto.response.QuizPage;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/expert/quizzes")
public class ExpertQuizListController {

    @GetMapping public QuizPage list(Authentication actor, @RequestParam(required=false) Long courseId,
    @RequestParam(defaultValue="") String search, @RequestParam(defaultValue="") String category, @RequestParam(required=false) Boolean active,
    @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size) {
        throw new ApiNotImplementedException();
    }
}
