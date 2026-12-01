package com.swp391.api.modules.payment.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import com.swp391.api.modules.payment.dto.response.PaymentResponse;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student/registrations/{id}/payment")
public class PaymentController {

    @PostMapping public PaymentResponse initiate(Authentication actor, @PathVariable Long id) {
        throw new ApiNotImplementedException();
    }

    @GetMapping public PaymentResponse status(Authentication actor, @PathVariable Long id) {
        throw new ApiNotImplementedException();
    }
}
