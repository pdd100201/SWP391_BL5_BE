package com.swp391.api.modules.blog.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.blog.dto.request.CommentRequest;
import com.swp391.api.modules.blog.dto.request.CommentStatusRequest;
import com.swp391.api.modules.blog.dto.response.BlogPage;
import com.swp391.api.modules.blog.dto.response.CommentResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1")
public class CommentController {

    @GetMapping("/public/posts/{postId}/comments")
    public BlogPage<CommentResponse> list(@PathVariable Long postId, Authentication actor,
        @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/public/posts/{postId}/comments/{id}")
    public CommentResponse detail(@PathVariable Long postId, @PathVariable Long id, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @GetMapping({"/manager/posts/{postId}/comments", "/admin/posts/{postId}/comments"})
    public BlogPage<CommentResponse> moderationList(@PathVariable Long postId, Authentication actor,
        @RequestParam(required=false) com.swp391.api.modules.blog.dto.enums.CommentStatus status,
        @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size) {
        throw new ApiNotImplementedException();
    }

    @GetMapping({"/manager/posts/{postId}/comments/{id}", "/admin/posts/{postId}/comments/{id}"})
    public CommentResponse moderationDetail(@PathVariable Long postId, @PathVariable Long id, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/student/posts/{postId}/comments") @ResponseStatus(HttpStatus.CREATED)
    public CommentResponse create(@PathVariable Long postId, @Valid @RequestBody CommentRequest request, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/student/comments/{id}")
    public CommentResponse update(@PathVariable Long id, @Valid @RequestBody CommentRequest request, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @DeleteMapping("/comments/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PatchMapping("/comments/{id}/status")
    public CommentResponse status(@PathVariable Long id, @Valid @RequestBody CommentStatusRequest request, Authentication actor) {
        throw new ApiNotImplementedException();
    }
}
