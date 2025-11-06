package com.example.ecommerce.controller;

import com.example.ecommerce.dto.product.CreateProductRequest;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller  // ✅ changed from @RestController to @Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    
    private final ProductService productService;
    
    // 🧭 Thymeleaf page for viewing products
    @GetMapping("/shop")
    public String shop(Model model) {
        model.addAttribute("products", productService.list(0, 50, null).getContent());
        return "products"; // loads templates/products.html
    }
    
    // ✅ still return JSON for APIs
    @ResponseBody
    @GetMapping("/api")
    public Page<Product> list(@RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "12") int size,
                              @RequestParam(required = false) String q) {
        return productService.list(page, size, q);
    }
    
    @ResponseBody
    @GetMapping("/api/{id}")
    public Product get(@PathVariable String id) {
        return productService.get(id);
    }
    
    @ResponseBody
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/api")
    public Product create(@Valid @RequestBody CreateProductRequest req) {
        return productService.create(req);
    }
    
    @ResponseBody
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/api/{id}")
    public Product update(@PathVariable String id, @Valid @RequestBody CreateProductRequest req) {
        return productService.update(id, req);
    }
    
    @ResponseBody
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/api/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
