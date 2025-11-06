package com.example.ecommerce.model;
import lombok.*;
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class CartItem {
    private String productId;
    private String name;
    private int quantity;
    private java.math.BigDecimal unitPrice;
}
