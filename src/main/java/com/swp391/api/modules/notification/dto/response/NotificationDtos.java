package com.swp391.api.modules.notification.dto.response;

import java.time.Instant;
import org.springframework.data.domain.*;
import org.springframework.transaction.annotation.*;

public final class NotificationDtos {
    private NotificationDtos() {}

    public record View(Long id,String type,String category,String title,String message,String link,Instant createdAt,Instant readAt) {}

    public record Summary(long unreadCount,Long latestId) {}
}
