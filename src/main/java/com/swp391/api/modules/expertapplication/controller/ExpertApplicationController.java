package com.swp391.api.modules.expertapplication.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.expertapplication.dto.request.Decision;
import com.swp391.api.modules.expertapplication.dto.response.ExpertApplicationDtos;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1")
public class ExpertApplicationController {

    @GetMapping("/expert-applications/mine") public ResponseEntity<ExpertApplicationDtos.View> mine(Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/admin/expert-applications") public Page<ExpertApplicationDtos.View> list(Authentication actor,
    @RequestParam(defaultValue="PENDING") String status,@RequestParam(defaultValue="") String search,@RequestParam(defaultValue="0") int page) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/admin/expert-applications/{id}") public ExpertApplicationDtos.View detail(Authentication actor,@PathVariable Long id) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/admin/expert-applications/{id}/review") public ExpertApplicationDtos.View review(Authentication actor,
    @PathVariable Long id,@Valid @RequestBody Decision decision) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/expert-applications/documents/{id}") public ResponseEntity<byte[]> download(Authentication actor,@PathVariable Long id) {
        throw new ApiNotImplementedException();
    }
}
