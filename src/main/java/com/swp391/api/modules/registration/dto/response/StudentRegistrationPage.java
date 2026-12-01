package com.swp391.api.modules.registration.dto.response;

import java.util.List;

public record StudentRegistrationPage(List<StudentRegistrationResponse> content,long totalElements,int totalPages,int number,int size) {}
