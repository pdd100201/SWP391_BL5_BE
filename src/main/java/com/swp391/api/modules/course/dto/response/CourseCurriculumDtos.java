package com.swp391.api.modules.course.dto.response;

import java.util.*;

public final class CourseCurriculumDtos {
    private CourseCurriculumDtos() {}

    public record QuizItem(Long id,String title,boolean active,int questionCount,Integer durationMinutes,Integer passRate,Integer maxAttempts) {}

    public record LessonItem(Long id,String title,Integer position,boolean active,long bankQuestions,List<QuizItem> quizzes) {}

    public record Outline(List<LessonItem> lessons,List<QuizItem> courseQuizzes,long sharedQuestions) {}
}
