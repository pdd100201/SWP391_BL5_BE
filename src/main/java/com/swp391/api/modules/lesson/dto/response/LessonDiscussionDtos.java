package com.swp391.api.modules.lesson.dto.response;

import java.time.Instant;
import java.util.*;
import org.springframework.data.domain.*;

public final class LessonDiscussionDtos {
    private LessonDiscussionDtos() {}

    public record QuestionView(Long id,Long courseId,String courseTitle,Long lessonId,String lessonTitle,
    Long authorId,String authorName,String title,String content,Instant createdAt,boolean hidden,
    Long acceptedAnswerId,boolean canResolve,boolean canModerate,boolean canReply) {}

    public record AnswerView(Long id,Long authorId,String authorName,String content,Instant createdAt,boolean hidden,boolean expert) {}

    public record Detail(QuestionView question,Page<AnswerView> answers) {}
}
