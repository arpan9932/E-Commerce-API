package com.example.ecommerce.controller;

import com.example.ecommerce.dto.checkout.PaymentIntentResponse;
import com.example.ecommerce.service.OrderService;
import com.example.ecommerce.service.StripeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/checkout")
@RequiredArgsConstructor
public class CheckoutController {
    private final StripeService stripeService;
    private final OrderService orderService;
    
    
    @PostMapping("/create-payment-intent")
    public ResponseEntity<PaymentIntentResponse> createPI(Authentication auth) throws Exception {
        PaymentIntentResponse res = stripeService.createPaymentIntent(auth.getName());
// Persist a pending order linked to the PaymentIntent id
        String paymentIntentId = res.getClientSecret().split("_secret")[0];
        orderService.createPendingOrderFromCart(auth.getName(), paymentIntentId);
        return ResponseEntity.ok(res);
    }
}
