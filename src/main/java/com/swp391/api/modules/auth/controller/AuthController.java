package com.swp391.api.modules.auth.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.auth.dto.request.ForgotPasswordRequest;
import com.swp391.api.modules.auth.dto.request.GoogleLoginRequest;
import com.swp391.api.modules.auth.dto.request.LoginRequest;
import com.swp391.api.modules.auth.dto.request.RefreshRequest;
import com.swp391.api.modules.auth.dto.request.RegisterRequest;
import com.swp391.api.modules.auth.dto.request.ResetPasswordRequest;
import com.swp391.api.modules.auth.dto.request.VerifyEmailRequest;
import com.swp391.api.modules.auth.dto.response.AuthMessageResponse;
import com.swp391.api.modules.auth.dto.response.TokenResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @PostMapping("/login")
    public TokenResponse login(@Valid @RequestBody LoginRequest request) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/google")
    public TokenResponse googleLogin(@Valid @RequestBody GoogleLoginRequest request) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/register")
    public ResponseEntity<AuthMessageResponse> register(@Valid @RequestBody RegisterRequest request) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/refresh")
    public TokenResponse refresh(@Valid @RequestBody RefreshRequest request) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/verify-email")
    public AuthMessageResponse verifyEmail(@Valid @RequestBody VerifyEmailRequest request) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/resend-verification")
    public AuthMessageResponse resendVerification(@Valid @RequestBody ForgotPasswordRequest request) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/logout")
    public AuthMessageResponse logout(@Valid @RequestBody RefreshRequest request) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/forgot-password")
    public AuthMessageResponse forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) {
        throw new ApiNotImplementedException();
    }

    @PostMapping("/reset-password")
    public AuthMessageResponse resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        throw new ApiNotImplementedException();
    }
}
