package com.swp391.api.modules.account.dto.response;

import com.swp391.api.modules.account.dto.enums.AccountStatus;
import java.time.Instant;
import java.util.Set;

public record AccountResponse(Long id, String email, String fullName, String phone,
        String avatarUrl, Set<String> roles, AccountStatus status, Instant lockedUntil) {}
