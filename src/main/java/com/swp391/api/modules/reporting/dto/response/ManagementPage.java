package com.swp391.api.modules.reporting.dto.response;

import java.util.List;

public record ManagementPage<T>(List<T> items, int page, int size, long totalElements, int totalPages) {}
