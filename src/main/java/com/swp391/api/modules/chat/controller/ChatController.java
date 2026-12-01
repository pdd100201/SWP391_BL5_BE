package com.swp391.api.modules.chat.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.chat.dto.response.ChatContactResponse;
import com.swp391.api.modules.chat.dto.response.ChatMessageResponse;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/chat")
public class ChatController {

    @GetMapping("/contact")
    public ChatContactResponse contact(@RequestParam Long peerId, @RequestParam Long courseId, org.springframework.security.core.Authentication actor) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/users")
    public Page<ChatContactResponse> users(@RequestParam(defaultValue = "") String query, @RequestParam(defaultValue = "0") int page) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/messages")
    public List<ChatMessageResponse> messages(@RequestParam Long peerId, @RequestParam Long courseId, @RequestParam(required = false) Long before) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/messages/search")
    public List<ChatMessageResponse> search(@RequestParam Long peerId, @RequestParam Long courseId,
                                           @RequestParam String query,
                                           @RequestParam(required = false) Long before) {
        throw new ApiNotImplementedException();
    }
}
