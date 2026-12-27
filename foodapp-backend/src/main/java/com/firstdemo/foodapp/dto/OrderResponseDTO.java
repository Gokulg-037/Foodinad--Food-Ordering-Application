package com.firstdemo.foodapp.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderResponseDTO {

    private Long id;
    private Long userId;
    private String status;
    private LocalDateTime orderDate;
    private BigDecimal totalAmount;
    private List<OrderItemResponseDTO> items;

    public OrderResponseDTO(Long id, Long userId, String status,
                            LocalDateTime orderDate,
                            BigDecimal totalAmount,
                            List<OrderItemResponseDTO> items) {
        this.id = id;
        this.userId = userId;
        this.status = status;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.items = items;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getStatus() { return status; }
    public LocalDateTime getOrderDate() { return orderDate; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public List<OrderItemResponseDTO> getItems() { return items; }
}