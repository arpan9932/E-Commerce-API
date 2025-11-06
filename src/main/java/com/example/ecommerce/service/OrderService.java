package com.example.ecommerce.service;

import com.example.ecommerce.model.Cart;
import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.OrderItem;
import com.example.ecommerce.model.PaymentStatus;
import com.example.ecommerce.repository.CartRepository;
import com.example.ecommerce.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    
    public Order createPendingOrderFromCart(String userId, String
            paymentIntentId) {
        Cart cart = cartRepository.findByUserId(userId).orElseThrow();
        Order order = Order.builder()
                .userId(userId)
                .items(cart.getItems().stream().map(i -> OrderItem.builder()
                        .productId(i.getProductId())
                        .name(i.getName())
                        .quantity(i.getQuantity())
                        .unitPrice(i.getUnitPrice())
                        .build()).collect(Collectors.toList()))
                .amount(cart.getTotal())
                .currency(cart.getCurrency())
                .paymentIntentId(paymentIntentId)
                .paymentStatus(PaymentStatus.PENDING)
                .createdAt(Instant.now())
                .build();
        return orderRepository.save(order);
    }
    
    public void markPaid(String paymentIntentId) {
        Order order =
                orderRepository.findByPaymentIntentId(paymentIntentId).orElseThrow();
        order.setPaymentStatus(PaymentStatus.PAID);
        orderRepository.save(order);
    }
    
    public void markFailed(String paymentIntentId) {
        Order order =
                orderRepository.findByPaymentIntentId(paymentIntentId).orElseThrow();
        order.setPaymentStatus(PaymentStatus.FAILED);
        orderRepository.save(order);
    }
}
