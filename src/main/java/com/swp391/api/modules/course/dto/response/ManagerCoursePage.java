package com.swp391.api.modules.course.dto.response;

import java.util.List;
import org.springframework.web.bind.annotation.*;

public record ManagerCoursePage(List<ManagerCourseResponse> content, long totalElements, int totalPages, int number) {}
