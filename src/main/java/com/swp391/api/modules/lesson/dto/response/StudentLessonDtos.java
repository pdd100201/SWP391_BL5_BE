package com.swp391.api.modules.lesson.dto.response;

import java.util.*;

public final class StudentLessonDtos {
    private StudentLessonDtos() {}

    public record LessonItem(Long id,String title,Integer position,boolean completed) {}

    public record LessonContent(Long id,String title,String content,Long videoMediaId) {}

    public record LessonQuiz(Long id,Long lessonId,String title,Integer durationMinutes,Integer passRate,int questionCount) {}

    public record LearningCourse(Long courseId,String courseTitle,String expertName,int completedLessons,int progressPercent,
    List<LessonItem> lessons,LessonContent currentLesson,List<LessonQuiz> quizzes) {}
}
