package com.swp391.api.modules.chat.dto.response;

import java.util.List;

public record ChatUserResponse(Long id, String fullName, String avatarUrl, List<String> roles) {}
