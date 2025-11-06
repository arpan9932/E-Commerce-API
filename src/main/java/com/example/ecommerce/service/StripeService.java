package com.example.ecommerce.service;

import com.example.ecommerce.dto.checkout.PaymentIntentResponse;
import com.example.ecommerce.model.Cart;
import com.example.ecommerce.repository.CartRepository;
import com.stripe.Stripe;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


import java.math.BigDecimal;


@Service
@RequiredArgsConstructor
public class StripeService {
    @Value("${app.stripe.secret-key}")
    private String stripeSecret;
    
    
    private final CartRepository cartRepository;
    
    
    @PostConstruct
    void init() { Stripe.apiKey = stripeSecret; }
    
    
    public PaymentIntentResponse createPaymentIntent(String userId) throws Exception {
        Cart cart = cartRepository.findByUserId(userId).orElseThrow();
        long amountInMinor = cart.getTotal().multiply(BigDecimal.valueOf(100)).longValueExact();
        
        
        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                .setAmount(amountInMinor)
                .setCurrency(cart.getCurrency())
                .setAutomaticPaymentMethods(PaymentIntentCreateParams.AutomaticPaymentMethods.builder().setEnabled(true).build())
                .putMetadata("userId", userId)
                .build();
        
        
        PaymentIntent pi = PaymentIntent.create(params);
        return new PaymentIntentResponse(pi.getClientSecret());
    }
}
