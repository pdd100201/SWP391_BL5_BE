package com.swp391.api.modules.blog.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.blog.dto.request.NewsletterSubscriptionRequest;
import com.swp391.api.modules.blog.dto.response.NewsletterMessageResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/public/newsletter")
public class PublicNewsletterController {

    @PostMapping("/subscriptions")
    public ResponseEntity<NewsletterMessageResponse> subscribe(@Valid @RequestBody NewsletterSubscriptionRequest request) {
        throw new ApiNotImplementedException();
    }
}
