package com.example.ecommerce.service;

import com.example.ecommerce.dto.product.CreateProductRequest;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    
    public Product create(CreateProductRequest req) {
        Product p = Product.builder()
                .name(req.getName())
                .description(req.getDescription())
                .price(req.getPrice())
                .currency(req.getCurrency())
                .inventory(req.getInventory())
                .imageUrl(req.getImageUrl())
                .active(req.isActive())
                .build();
        return productRepository.save(p);
    }
    
    public Page<Product> list(int page, int size, String q) {
        PageRequest pr = PageRequest.of(page, size);
        if (q == null || q.isBlank()) return productRepository.findByActiveTrue(pr);
        String regex = ".*" + q + ".*";
        return productRepository.findByNameRegexAndActiveTrue(regex, pr);
    }
    
    public Product get(String id) {
        return productRepository.findById(id).orElseThrow();
    }
    
    public Product update(String id, CreateProductRequest req) {
        Product p = get(id);
        p.setName(req.getName());
        p.setDescription(req.getDescription());
        p.setPrice(req.getPrice());
        p.setCurrency(req.getCurrency());
        p.setInventory(req.getInventory());
        p.setImageUrl(req.getImageUrl());
        p.setActive(req.isActive());
        return productRepository.save(p);
    }
    
    public void delete(String id) {
        productRepository.deleteById(id);
    }
    
}
