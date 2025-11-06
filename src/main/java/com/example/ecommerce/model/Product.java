package com.example.ecommerce.model;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
@Document("products")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Product {
    @Id
    private String id;
    private String name;
    private String description;
    private BigDecimal price; // in major units
    private String currency; // e.g. "usd", "inr"
    private Integer inventory;
    private String imageUrl;
    private boolean active;
}

