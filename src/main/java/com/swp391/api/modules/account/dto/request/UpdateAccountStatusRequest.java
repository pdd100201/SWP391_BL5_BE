package com.swp391.api.modules.account.dto.request;

import com.swp391.api.modules.account.dto.enums.AccountStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateAccountStatusRequest(@NotNull AccountStatus status) {}
