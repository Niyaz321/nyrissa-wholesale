package com.nyrissa.wholesale_portal.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "inquiries")
@Data
public class Inquiry {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id" , nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "product_id" , nullable = false)
    private Product product;

    private String message ;

    private LocalDateTime createdAt = LocalDateTime.now();
}
