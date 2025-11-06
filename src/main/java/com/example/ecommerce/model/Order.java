package com.example.ecommerce.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
@Document("orders")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Order {
    @Id
    private String id;
    private String userId;
    private List<OrderItem> items;
    private BigDecimal amount;
    private String currency;
    private String paymentIntentId;
    private PaymentStatus paymentStatus;
    private Instant createdAt;
}

