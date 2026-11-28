package com.nyrissa.wholesale_portal.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "products")
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name ;

    @Column(length = 1000)
    private String description;

    // whole sale price optional
    private Double wholesalePrice;

    // true = show price , false = "price on Request"
    private boolean showPrice = false;

    @Column(nullable=false)
    private String imageUrl;

    private String category;


}
