package com.swp391.api.modules.certificate.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.certificate.dto.request.PolicyRequest;
import com.swp391.api.modules.certificate.dto.request.RevokeRequest;
import com.swp391.api.modules.certificate.dto.response.CertificateDtos;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
public class CertificateController {

    @GetMapping("/api/v1/student/certificates")
    public Page<CertificateDtos.View> mine(Authentication a,@RequestParam(defaultValue="") String search,@RequestParam(defaultValue="all") String status,@RequestParam(defaultValue="0") int page) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/api/v1/student/certificates/courses")
    public Page<CertificateDtos.Eligibility> courses(Authentication a,@RequestParam(defaultValue="") String search,@RequestParam(defaultValue="0") int page) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/api/v1/student/certificates/courses/{courseId}/check")
    public CertificateDtos.Eligibility check(Authentication a,@PathVariable Long courseId) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/api/v1/student/certificates/{id}")
    public CertificateDtos.View detail(Authentication a,@PathVariable Long id) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/api/v1/student/certificates/{id}/pdf")
    public ResponseEntity<byte[]> pdf(Authentication a,@PathVariable Long id) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/api/v1/public/certificates/{code}")
    public ResponseEntity<CertificateDtos.PublicView> verify(@PathVariable String code) {
        throw new ApiNotImplementedException();
    }

    @GetMapping({"/api/v1/admin/certificates","/api/v1/manager/certificates"})
    public Page<CertificateDtos.View> list(Authentication a,@RequestParam(defaultValue="") String search,@RequestParam(defaultValue="all") String status,@RequestParam(required=false) Long courseId,@RequestParam(defaultValue="0") int page) {
        throw new ApiNotImplementedException();
    }

    @GetMapping({"/api/v1/admin/certificates/courses","/api/v1/manager/certificates/courses"})
    public Page<CertificateDtos.CourseOption> options(Authentication a,@RequestParam(defaultValue="") String search,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="false") boolean eligibleOnly) {
        throw new ApiNotImplementedException();
    }

    @GetMapping({"/api/v1/admin/certificates/courses/{courseId}/policy","/api/v1/manager/certificates/courses/{courseId}/policy"})
    public CertificateDtos.PolicyOptions policy(Authentication a,@PathVariable Long courseId) {
        throw new ApiNotImplementedException();
    }

    @PostMapping({"/api/v1/admin/certificates/courses/{courseId}/policy","/api/v1/manager/certificates/courses/{courseId}/policy"})
    public CertificateDtos.PolicyView save(Authentication a,@PathVariable Long courseId,@Valid @RequestBody PolicyRequest request) {
        throw new ApiNotImplementedException();
    }

    @GetMapping({"/api/v1/admin/certificates/{id}","/api/v1/manager/certificates/{id}"})
    public CertificateDtos.View managementDetail(Authentication a,@PathVariable Long id) {
        throw new ApiNotImplementedException();
    }

    @GetMapping({"/api/v1/admin/certificates/{id}/audit","/api/v1/manager/certificates/{id}/audit"})
    public Page<CertificateDtos.AuditView> history(Authentication a,@PathVariable Long id,@RequestParam(defaultValue="0") int page) {
        throw new ApiNotImplementedException();
    }

    @PostMapping({"/api/v1/admin/certificates/{id}/revoke","/api/v1/manager/certificates/{id}/revoke"})
    public CertificateDtos.View revoke(Authentication a,@PathVariable Long id,@Valid @RequestBody RevokeRequest request) {
        throw new ApiNotImplementedException();
    }

    @GetMapping({"/api/v1/admin/certificates/{id}/pdf","/api/v1/manager/certificates/{id}/pdf"})
    public ResponseEntity<byte[]> managementPdf(Authentication a,@PathVariable Long id) {
        throw new ApiNotImplementedException();
    }
}
