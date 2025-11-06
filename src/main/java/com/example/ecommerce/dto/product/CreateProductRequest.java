package com.example.ecommerce.dto.product;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
@Data
public class CreateProductRequest {
    @NotBlank
    private String name;
    private String description;
    @NotNull @Positive private BigDecimal price;
    @NotBlank private String currency;
    @NotNull @PositiveOrZero private Integer inventory;
    private String imageUrl;
    private boolean active = true;
}

