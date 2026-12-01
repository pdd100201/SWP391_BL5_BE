package com.swp391.api.modules.expertapplication.dto.response;

import com.swp391.api.modules.expertapplication.dto.enums.ExpertApplicationStatus;
import jakarta.validation.constraints.*;
import java.time.Instant;
import java.util.*;
import org.springframework.data.domain.*;
import org.springframework.transaction.annotation.*;

public final class ExpertApplicationDtos {
    private ExpertApplicationDtos() {}

    public record DocumentView(Long id,String name,String contentType,long sizeBytes) {}

    public record View(Long id,Long applicantId,String applicantName,String applicantEmail,String applicantPhone,
    String specialty,int experienceYears,String experience,String introduction,String portfolioUrl,
    ExpertApplicationStatus status,Instant submittedAt,Instant reviewedAt,String reviewerName,String reviewReason,
    List<DocumentView> documents) {}

    public record Download(String name,String contentType,byte[] content) {}
}
