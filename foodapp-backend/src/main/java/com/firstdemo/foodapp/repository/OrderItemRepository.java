package com.firstdemo.foodapp.repository;

import com.firstdemo.foodapp.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}