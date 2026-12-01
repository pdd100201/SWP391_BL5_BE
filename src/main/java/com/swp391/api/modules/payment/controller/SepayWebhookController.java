package com.swp391.api.modules.payment.controller;

import com.swp391.api.common.exception.ApiNotImplementedException;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
public class SepayWebhookController {

    @PostMapping(value = "/api/v1/public/payments/sepay/webhook", consumes = "application/json")
    public Map<String, Boolean> receive(@RequestHeader(value = "Authorization", required = false) String authorization,
            @RequestBody String body) {
        throw new ApiNotImplementedException();
    }
}
