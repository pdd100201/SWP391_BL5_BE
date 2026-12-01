package com.swp391.api.modules.registration.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.registration.dto.request.RegistrationRequest;
import com.swp391.api.modules.registration.dto.response.StudentRegistrationPage;
import com.swp391.api.modules.registration.dto.response.StudentRegistrationResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/student/registrations")
public class StudentRegistrationController {

    @PostMapping public ResponseEntity<StudentRegistrationResponse> register(Authentication actor,@Valid @RequestBody RegistrationRequest request) {
        throw new ApiNotImplementedException();
    }

    @GetMapping public StudentRegistrationPage list(Authentication actor,
    @RequestParam(required=false) String q,
    @RequestParam(required=false) com.swp391.api.modules.registration.dto.enums.RegistrationStatus status,
    @RequestParam(required=false) com.swp391.api.modules.course.dto.enums.PackageDuration packageDuration,
    @RequestParam(required=false) java.math.BigDecimal minAmount,
    @RequestParam(required=false) java.math.BigDecimal maxAmount,
    @RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/{id}") public StudentRegistrationResponse get(Authentication actor,@PathVariable Long id) {
        throw new ApiNotImplementedException();
    }
}
