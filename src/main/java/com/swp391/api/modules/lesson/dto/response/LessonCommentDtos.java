package com.swp391.api.modules.lesson.dto.response;

import java.time.Instant;
import java.util.*;
import org.springframework.data.domain.*;

public final class LessonCommentDtos {
    private LessonCommentDtos() {}

    public record CommentView(Long id,Long lessonId,Long parentId,Long authorId,String authorName,
    String avatarUrl,String content,Instant createdAt,long likeCount,boolean likedByMe,long replyCount,boolean edited,boolean deleted) {}
}
