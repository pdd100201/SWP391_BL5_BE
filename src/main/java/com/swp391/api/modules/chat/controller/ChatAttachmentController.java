package com.swp391.api.modules.chat.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.chat.dto.response.ChatAttachmentResponse;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController @RequestMapping("/api/v1/chat/attachments")
public class ChatAttachmentController {

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE) @ResponseStatus(HttpStatus.CREATED)
    public ChatAttachmentResponse upload(@RequestParam MultipartFile file, @RequestParam Long recipientId, @RequestParam Long courseId) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resource> download(@PathVariable Long id) {
        throw new ApiNotImplementedException();
    }
}
