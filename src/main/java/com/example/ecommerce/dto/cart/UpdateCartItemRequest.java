package com.example.ecommerce.dto.cart;

import jakarta.validation.constraints.*;
import lombok.Data;
@Data
public class UpdateCartItemRequest {
    @NotBlank private String productId;
    @PositiveOrZero private int quantity;
}

