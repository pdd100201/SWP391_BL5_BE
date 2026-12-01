package com.swp391.api.modules.quiz.dto.response;

import java.io.*;
import java.util.*;

public final class QuestionImportDtos {
    private QuestionImportDtos() {}

    public record RowError(int row, String message) {}

    public record ImportResult(int imported, List<RowError> errors) {}
}
