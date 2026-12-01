package com.swp391.api.modules.reporting.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.registration.dto.enums.RegistrationStatus;
import com.swp391.api.modules.reporting.dto.enums.ReportKind;
import com.swp391.api.modules.reporting.dto.response.ReportResponse;
import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/reports")
public class ReportController {

    @GetMapping public List<ReportKind> available() {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/{kind}")
    public ReportResponse read(@PathVariable ReportKind kind,
            @RequestParam(required=false) Long courseId, @RequestParam(required=false) RegistrationStatus status,
            @RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate to,
            @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="20") int size) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/{kind}/export")
    public ResponseEntity<byte[]> export(@PathVariable ReportKind kind,
            @RequestParam(required=false) Long courseId, @RequestParam(required=false) RegistrationStatus status,
            @RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate to) {
        throw new ApiNotImplementedException();
    }
}
