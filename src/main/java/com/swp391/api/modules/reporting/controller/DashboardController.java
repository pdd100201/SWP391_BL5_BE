package com.swp391.api.modules.reporting.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.reporting.dto.response.DashboardResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin/dashboard")
public class DashboardController {

    @GetMapping
    public DashboardResponse read() {
        throw new ApiNotImplementedException();
    }
}
