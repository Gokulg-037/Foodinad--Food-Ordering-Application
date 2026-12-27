package com.firstdemo.foodapp.dto;

import java.math.BigDecimal;
import java.util.List;

public class CartResponseDTO {

    private Long id;
    private Long userId;
    private List<CartItemResponseDTO> items;
    private BigDecimal totalAmount;

    public CartResponseDTO(Long id, Long userId,
                           List<CartItemResponseDTO> items,
                           BigDecimal totalAmount) {
        this.id = id;
        this.userId = userId;
        this.items = items;
        this.totalAmount = totalAmount;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public List<CartItemResponseDTO> getItems() { return items; }
    public BigDecimal getTotalAmount() { return totalAmount; }
}