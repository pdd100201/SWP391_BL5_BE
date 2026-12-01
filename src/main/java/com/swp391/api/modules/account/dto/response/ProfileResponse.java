package com.swp391.api.modules.account.dto.response;

import java.util.Set;

public record ProfileResponse(Long id, String email, String fullName, String phone,
        String avatarUrl, Set<String> roles) {}
