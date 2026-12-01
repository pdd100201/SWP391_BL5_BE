package com.swp391.api.modules.course.dto.response;

import java.time.Instant;
import org.springframework.data.domain.*;

public final class CourseAnnouncementDtos {
    private CourseAnnouncementDtos() {}

    public record View(Long id,String title,String message,int recipientCount,Instant createdAt) {}
}
