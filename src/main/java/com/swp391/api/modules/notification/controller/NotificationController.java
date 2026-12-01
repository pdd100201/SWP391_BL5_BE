package com.swp391.api.modules.notification.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.notification.dto.request.ReadAllRequest;
import com.swp391.api.modules.notification.dto.response.NotificationDtos;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/notifications")
public class NotificationController {

    @GetMapping public Page<NotificationDtos.View> list(Authentication actor,@RequestParam(defaultValue="false") boolean unreadOnly,
    @RequestParam(defaultValue="all") String category,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/summary") public NotificationDtos.Summary summary(Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/{id}/read") public void read(Authentication actor,@PathVariable Long id) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/read-all") public void all(Authentication actor,@Valid @RequestBody ReadAllRequest request) {
        throw new ApiNotImplementedException();
    }
}
