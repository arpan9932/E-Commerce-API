package com.example.ecommerce.repository;

import com.example.ecommerce.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;
public interface OrderRepository extends MongoRepository<Order, String> {
    Optional<Order> findByPaymentIntentId(String paymentIntentId);
}
