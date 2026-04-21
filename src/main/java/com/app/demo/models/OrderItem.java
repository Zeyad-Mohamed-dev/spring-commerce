package com.app.demo.models;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter 
@Setter
@NoArgsConstructor
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    private Product product; // Link to the actual product
    @ManyToOne
    private Order order;

    private String productName; // Snapshot: in case the product name changes
    private Long priceAtPurchase; // Snapshot: the price the user actually paid
    private Integer quantity;
}