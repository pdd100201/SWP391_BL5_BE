package com.swp391.api.modules.auth.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.auth.dto.response.PublicAuthConfiguration;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthConfigurationController {

    @GetMapping("/api/v1/auth/config")
    public PublicAuthConfiguration configuration() {
        throw new ApiNotImplementedException();
    }
}
