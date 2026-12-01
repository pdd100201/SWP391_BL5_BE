package com.swp391.api.modules.account.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.account.dto.request.ChangePasswordRequest;
import com.swp391.api.modules.account.dto.request.UpdateProfileRequest;
import com.swp391.api.modules.account.dto.response.AccountMessageResponse;
import com.swp391.api.modules.account.dto.response.ProfileResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/profile")
public class ProfileController {

    @GetMapping
    public ProfileResponse current() {
        throw new ApiNotImplementedException();
    }

    @PatchMapping
    public ProfileResponse update(@Valid @RequestBody UpdateProfileRequest request) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/change-password")
    public AccountMessageResponse changePassword(@Valid @RequestBody ChangePasswordRequest request) {
        throw new ApiNotImplementedException();
    }
}
