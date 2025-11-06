package com.example.ecommerce.controller;

import com.example.ecommerce.dto.cart.AddToCartRequest;
import com.example.ecommerce.dto.cart.UpdateCartItemRequest;
import com.example.ecommerce.model.Cart;
import com.example.ecommerce.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller  // ✅ allows returning Thymeleaf templates
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {
    
    private final CartService cartService;
    
    // 🧭 HTML view for user’s cart
    @GetMapping("/mycart")
    public String myCart(Model model, Authentication auth) {
        if (auth != null) {
            model.addAttribute("cart", cartService.getOrCreateCart(auth.getName()));
        } else {
            model.addAttribute("cart", null);
        }
        return "cart"; // renders templates/cart.html
    }
    
    // ✅ JSON endpoints remain
    @ResponseBody
    @GetMapping("/api")
    public Cart getCart(Authentication auth) {
        return cartService.getOrCreateCart(auth.getName());
    }
    
    @ResponseBody
    @PostMapping("/api/items")
    public Cart addItem(Authentication auth, @Valid @RequestBody AddToCartRequest req) {
        return cartService.addItem(auth.getName(), req);
    }
    
    @ResponseBody
    @PutMapping("/api/items")
    public Cart updateItem(Authentication auth, @Valid @RequestBody UpdateCartItemRequest req) {
        return cartService.updateItem(auth.getName(), req);
    }
    
    @ResponseBody
    @DeleteMapping("/api/items/{productId}")
    public Cart removeItem(Authentication auth, @PathVariable String productId) {
        return cartService.removeItem(auth.getName(), productId);
    }
}
