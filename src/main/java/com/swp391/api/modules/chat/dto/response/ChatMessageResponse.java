package com.swp391.api.modules.chat.dto.response;

import java.time.Instant;

public record ChatMessageResponse(Long id, ChatUserResponse sender, Long recipientId, Long courseId,
        String clientMessageId, String content, Instant sentAt, ChatAttachmentResponse attachment) {}
