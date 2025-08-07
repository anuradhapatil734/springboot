package com.crud1.crud1.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name ="Product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 100,nullable = false)
    private String productName;
    @Column(length = 500)
    private String productDescription;
    @Column(nullable = false)
    private Double productPrice;
}
