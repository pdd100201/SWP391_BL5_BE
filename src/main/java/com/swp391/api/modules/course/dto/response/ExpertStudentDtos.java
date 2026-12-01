package com.swp391.api.modules.course.dto.response;

import java.time.Instant;
import java.util.*;

public final class ExpertStudentDtos {
    private ExpertStudentDtos() {}

    public record Student(Long id, String fullName, String avatarUrl, Instant registeredAt, String registrationStatus,
    boolean currentAccess, long completedLessons, long totalLessons, String learningStatus, boolean canChat) {}

    public record Summary(long registrations, long students, long currentAccess, long notStarted, long learning, long completed) {}

    public record StudentPage(List<Student> content, long totalElements, int totalPages, int number, Summary summary) {}

    public record LessonResult(Long id, String title, boolean completed, Instant completedAt) {}

    public record QuizResult(Long id, String title, Instant startedAt, Instant submittedAt, Double score, boolean passed) {}

    public record Detail(Student student, List<LessonResult> lessons, List<QuizResult> attempts) {}
}
