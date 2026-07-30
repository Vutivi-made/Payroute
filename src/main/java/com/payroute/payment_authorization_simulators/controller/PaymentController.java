package com.payroute.payment_authorization_simulators.controller;

import com.payroute.payment_authorization_simulators.dto.PaymentRequest;
import com.payroute.payment_authorization_simulators.dto.PaymentResponse;
import com.payroute.payment_authorization_simulators.service.PaymentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
    @PostMapping("/authorize")
    public PaymentResponse authorizePayment(
            @RequestBody PaymentRequest request) {

        return paymentService.authorizePayment(request);

    }
}

