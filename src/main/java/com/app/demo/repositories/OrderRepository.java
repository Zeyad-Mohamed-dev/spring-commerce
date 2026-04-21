package com.app.demo.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.demo.models.Order;

public interface OrderRepository extends JpaRepository<Order, UUID>{
    
}
