package com.swp391.api.modules.media.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.media.dto.response.UploadResponse;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController @RequestMapping("/api/v1/media")
public class MediaController {

    @PostMapping(consumes="multipart/form-data") @ResponseStatus(HttpStatus.CREATED)
    public UploadResponse upload(@RequestParam MultipartFile file, @RequestParam String purpose, @RequestParam(required=false) Long courseId, Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/{id}/playback") public org.springframework.http.ResponseEntity<Map<String,String>> playback(@PathVariable Long id, Authentication actor) {
        throw new ApiNotImplementedException();
    }
}
