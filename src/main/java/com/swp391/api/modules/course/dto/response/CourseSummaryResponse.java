package com.swp391.api.modules.course.dto.response;

import java.math.BigDecimal;
import java.util.List;

public record CourseSummaryResponse(Long id, String title, String description, String category, BigDecimal price, String thumbnailUrl, String expertName, List<BigDecimal> packagePrices) {}
