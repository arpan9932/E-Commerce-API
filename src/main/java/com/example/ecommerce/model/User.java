package com.example.ecommerce.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Document("users")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class User {
    @Id
    private String id;
    private String email;
    private String password;
    private Role role;
}

