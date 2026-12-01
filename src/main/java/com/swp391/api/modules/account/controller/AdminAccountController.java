package com.swp391.api.modules.account.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.account.dto.enums.AccountStatus;
import com.swp391.api.modules.account.dto.request.CreateAccountRequest;
import com.swp391.api.modules.account.dto.request.UpdateAccountRequest;
import com.swp391.api.modules.account.dto.request.UpdateAccountStatusRequest;
import com.swp391.api.modules.account.dto.response.AccountResponse;
import com.swp391.api.modules.reporting.dto.response.ManagementPage;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/admin/accounts")
public class AdminAccountController {

    @GetMapping
    public ManagementPage<AccountResponse> list(@RequestParam(required = false) String q,
            @RequestParam(required = false) String role,
            @RequestParam(required = false) AccountStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        throw new ApiNotImplementedException();
    }

    @GetMapping("/{id}")
    public AccountResponse detail(@PathVariable long id) {
        throw new ApiNotImplementedException();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse create(@Valid @RequestBody CreateAccountRequest request) {
        throw new ApiNotImplementedException();
    }

    @PutMapping("/{id}")
    public AccountResponse update(@PathVariable long id,
            @Valid @RequestBody UpdateAccountRequest request) {
        throw new ApiNotImplementedException();
    }

    @PatchMapping("/{id}/status")
    public AccountResponse updateStatus(@PathVariable long id,
            @Valid @RequestBody UpdateAccountStatusRequest request) {
        throw new ApiNotImplementedException();
    }
}
