package com.swp391.api.modules.certificate.dto.response;

import java.time.Instant;
import java.util.*;
import org.springframework.data.domain.*;

public final class CertificateDtos {
    private CertificateDtos() {}

    public record Item(Long id,String title,boolean complete) {}

    public record View(Long id,Long courseId,String code,String status,String studentName,String courseTitle,
    String expertName,String issuerName,int policyVersion,Instant issuedAt,Instant revokedAt,String revocationReason) {}

    public record PublicView(String code,String status,String studentName,String courseTitle,String issuerName,Instant issuedAt,Instant revokedAt) {}

    public record Eligibility(Long courseId,String courseTitle,boolean enabled,boolean eligible,
    List<String> reasons,List<Item> lessons,List<Item> quizzes,View certificate) {}

    public record PolicyView(Long id,int version,boolean enabled,String issuerName,String configuredBy,Instant createdAt,List<Item> lessons,List<Item> quizzes) {}

    public record PolicyOptions(Long courseId,String courseTitle,String courseStatus,List<Item> lessons,List<Item> quizzes,PolicyView current,List<PolicyView> history) {}

    public record CourseOption(Long id,String title,String status,String expertName) {}

    public record AuditView(Long id,String action,String actorName,String reason,Instant occurredAt) {}
}
