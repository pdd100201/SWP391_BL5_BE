package com.swp391.api.modules.blog.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.blog.dto.request.PostSubmissionRequest;
import com.swp391.api.modules.blog.dto.response.BlogPage;
import com.swp391.api.modules.blog.dto.response.ManagedPostResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/posts/submissions")
public class PostSubmissionController {

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ManagedPostResponse submit(@Valid @RequestBody PostSubmissionRequest request, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/mine")
    public BlogPage<ManagedPostResponse> mine(Authentication actor,
        @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="10") int size) {
        throw new ApiNotImplementedException();
    }
}
