package com.example.ecommerce.service;


import com.example.ecommerce.dto.cart.AddToCartRequest;
import com.example.ecommerce.dto.cart.UpdateCartItemRequest;
import com.example.ecommerce.model.*;
import com.example.ecommerce.repository.CartRepository;
import com.example.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    
    public Cart getOrCreateCart(String userId) {
        return cartRepository.findByUserId(userId).orElseGet(() -> {
            Cart c =
                    Cart.builder().userId(userId).currency("usd").total(BigDecimal.ZERO).build();
            return cartRepository.save(c);
        });
    }
    
    public Cart addItem(String userId, AddToCartRequest req) {
        Cart cart = getOrCreateCart(userId);
        Product p = productRepository.findById(req.getProductId()).orElseThrow();
        Optional<CartItem> exists = cart.getItems().stream().filter(i ->
                i.getProductId().equals(p.getId())).findFirst();
        if (exists.isPresent()) {
            CartItem item = exists.get();
            item.setQuantity(item.getQuantity() + req.getQuantity());
        } else {
            cart.getItems().add(CartItem.builder()
                    .productId(p.getId())
                    .name(p.getName())
                    .quantity(req.getQuantity())
                    .unitPrice(p.getPrice())
                    .build());
        }
        recalc(cart);
        return cartRepository.save(cart);
    }
    
    public Cart updateItem(String userId, UpdateCartItemRequest req) {
        Cart cart = getOrCreateCart(userId);
        cart.getItems().removeIf(i -> i.getProductId().equals(req.getProductId())
                && req.getQuantity() == 0);
        cart.getItems().stream().filter(i ->
                        i.getProductId().equals(req.getProductId())).findFirst()
                .ifPresent(i -> i.setQuantity(req.getQuantity()));
        recalc(cart);
        return cartRepository.save(cart);
    }
    
    public Cart removeItem(String userId, String productId) {
        Cart cart = getOrCreateCart(userId);
        cart.getItems().removeIf(i -> i.getProductId().equals(productId));
        recalc(cart);
        return cartRepository.save(cart);
    }
    
    private void recalc(Cart cart) {
        BigDecimal total = cart.getItems().stream()
                .map(i -> i.getUnitPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        cart.setTotal(total);
    }
}
