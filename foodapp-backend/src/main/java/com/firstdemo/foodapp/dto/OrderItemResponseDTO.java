package com.firstdemo.foodapp.dto;

import java.math.BigDecimal;

public class OrderItemResponseDTO {

    private Long id;
    private Long foodId;
    private String foodName;
    private Integer quantity;
    private BigDecimal price;
    private BigDecimal subtotal;

    public OrderItemResponseDTO(Long id, Long foodId, String foodName,
                                Integer quantity, BigDecimal price,
                                BigDecimal subtotal) {
        this.id = id;
        this.foodId = foodId;
        this.foodName = foodName;
        this.quantity = quantity;
        this.price = price;
        this.subtotal = subtotal;
    }

    public Long getId() { return id; }
    public Long getFoodId() { return foodId; }
    public String getFoodName() { return foodName; }
    public Integer getQuantity() { return quantity; }
    public BigDecimal getPrice() { return price; }
    public BigDecimal getSubtotal() { return subtotal; }
}