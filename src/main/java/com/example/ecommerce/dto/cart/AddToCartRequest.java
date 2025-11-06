package com.example.ecommerce.dto.cart;

import jakarta.validation.constraints.*;
import lombok.Data;
@Data
public class AddToCartRequest {
    @NotBlank private String productId;
    @Positive private int quantity;
}

