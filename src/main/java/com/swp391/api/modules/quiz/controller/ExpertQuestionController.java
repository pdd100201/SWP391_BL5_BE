package com.swp391.api.modules.quiz.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.quiz.dto.request.QuestionRequest;
import com.swp391.api.modules.quiz.dto.request.StatusRequest;
import com.swp391.api.modules.quiz.dto.response.ExpertQuestionPage;
import com.swp391.api.modules.quiz.dto.response.QuestionImportDtos;
import com.swp391.api.modules.quiz.dto.response.QuestionResponse;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController @RequestMapping("/api/v1/expert/courses/{courseId}/questions")
public class ExpertQuestionController {

    @GetMapping public ExpertQuestionPage list(@PathVariable Long courseId, Authentication actor,
    @RequestParam(defaultValue="") String search, @RequestParam(defaultValue="") String type,
    @RequestParam(required=false) Boolean active, @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size, @RequestParam(required=false) Long lessonId) {
        throw new ApiNotImplementedException();
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED) public QuestionResponse create(@PathVariable Long courseId, Authentication actor, @Valid @RequestBody QuestionRequest request) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/{id}") public QuestionResponse update(@PathVariable Long courseId,@PathVariable Long id,Authentication actor,@Valid @RequestBody QuestionRequest request) {
        throw new ApiNotImplementedException();
    }

    @PatchMapping("/{id}/status") public QuestionResponse status(@PathVariable Long courseId,@PathVariable Long id,Authentication actor,@Valid @RequestBody StatusRequest request) {
        throw new ApiNotImplementedException();
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long courseId,@PathVariable Long id,Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/template") public ResponseEntity<byte[]> template(@PathVariable Long courseId,Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PostMapping(value="/import",consumes="multipart/form-data") public QuestionImportDtos.ImportResult importFile(@PathVariable Long courseId,Authentication actor,@RequestParam MultipartFile file) {
        throw new ApiNotImplementedException();
    }
}
