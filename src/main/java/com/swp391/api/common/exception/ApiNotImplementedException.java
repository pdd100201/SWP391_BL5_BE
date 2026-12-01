package com.swp391.api.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public final class ApiNotImplementedException extends ResponseStatusException {

    public ApiNotImplementedException() {
        super(HttpStatus.NOT_IMPLEMENTED, "API implementation pending");
    }
}
