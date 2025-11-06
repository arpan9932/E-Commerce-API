package com.example.ecommerce.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {
    
    @GetMapping("/")
    public String home() {
        return "index"; // loads templates/index.html
    }
    
    @GetMapping("/login")
    public String loginPage() {
        return "login"; // templates/login.html
    }
    
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }
    
    @GetMapping("/products")
    public String productsPage() {
        return "products";
    }
    
    @GetMapping("/cart")
    public String cartPage() {
        return "cart";
    }
}
