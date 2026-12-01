package com.swp391.api.modules.blog.dto.response;

import java.util.List;

public record BlogPage<T>(List<T> content, long totalElements, int totalPages, int number) {}
