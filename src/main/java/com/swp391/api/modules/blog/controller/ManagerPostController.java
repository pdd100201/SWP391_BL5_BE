package com.swp391.api.modules.blog.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.blog.dto.request.PostRequest;
import com.swp391.api.modules.blog.dto.request.PostReviewRequest;
import com.swp391.api.modules.blog.dto.response.BlogPage;
import com.swp391.api.modules.blog.dto.response.ManagedPostResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/manager/posts")
public class ManagerPostController {

    @GetMapping public BlogPage<ManagedPostResponse> list(Authentication actor, @RequestParam(defaultValue="0") int page,
    @RequestParam(defaultValue="10") int size) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/{id}") public ManagedPostResponse detail(@PathVariable Long id, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ManagedPostResponse create(@Valid @RequestBody PostRequest request, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/{id}") public ManagedPostResponse update(@PathVariable Long id, @Valid @RequestBody PostRequest request, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PatchMapping("/{id}/review") public ManagedPostResponse review(@PathVariable Long id,
    @Valid @RequestBody PostReviewRequest request, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, Authentication actor) {
        throw new ApiNotImplementedException();
    }
}
