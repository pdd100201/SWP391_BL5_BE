package com.swp391.api.modules.lesson.dto.response;

public record LessonResponse(Long id, String title, String content, Integer position, boolean active, Long videoMediaId) {}
