package com.swp391.api.modules.course.dto.response;

import java.util.List;

public final class CourseSubmissionReadinessDtos {
    private CourseSubmissionReadinessDtos() {}

    public record Check(String code, String label, boolean complete) {}

    public record Readiness(boolean eligible, boolean ready, List<Check> checks) {}
}
