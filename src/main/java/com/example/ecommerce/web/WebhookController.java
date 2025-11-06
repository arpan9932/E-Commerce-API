package com.example.ecommerce.web;

import com.example.ecommerce.service.OrderService;
import com.stripe.exception.SignatureVerificationException;
import com.stripe.model.Event;
import com.stripe.net.Webhook;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/stripe")
@RequiredArgsConstructor
public class WebhookController {
    private final OrderService orderService;
    
    
    @Value("${app.stripe.webhook-secret}")
    private String endpointSecret;
    
    
    @PostMapping("/webhook")
    public ResponseEntity<String> handle(@RequestBody String payload, @RequestHeader("Stripe-Signature") String sigHeader) {
        Event event;
        try {
            event = Webhook.constructEvent(payload, sigHeader, endpointSecret);
        } catch (SignatureVerificationException e) {
            return ResponseEntity.status(400).body("Invalid signature");
        }
        
        
        switch (event.getType()) {
            case "payment_intent.succeeded" -> {
                String id = ((com.stripe.model.PaymentIntent) event.getDataObjectDeserializer().getObject().get()).getId();
                orderService.markPaid(id);
            }
            case "payment_intent.payment_failed" -> {
                String id = ((com.stripe.model.PaymentIntent) event.getDataObjectDeserializer().getObject().get()).getId();
                orderService.markFailed(id);
            }
            default -> {}
        }
        return ResponseEntity.ok("received");
    }
}
