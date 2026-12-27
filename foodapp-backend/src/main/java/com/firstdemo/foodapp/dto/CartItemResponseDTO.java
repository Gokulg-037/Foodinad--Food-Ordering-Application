package com.firstdemo.foodapp.dto;

import java.math.BigDecimal;

public class CartItemResponseDTO {

    private Long id;
    private Long foodId;
    private String foodName;
    private BigDecimal price;
    private Integer quantity;
    private BigDecimal subtotal;

    public CartItemResponseDTO(Long id, Long foodId, String foodName,
                               BigDecimal price, Integer quantity,
                               BigDecimal subtotal) {
        this.id = id;
        this.foodId = foodId;
        this.foodName = foodName;
        this.price = price;
        this.quantity = quantity;
        this.subtotal = subtotal;
    }

    public Long getId() { return id; }
    public Long getFoodId() { return foodId; }
    public String getFoodName() { return foodName; }
    public BigDecimal getPrice() { return price; }
    public Integer getQuantity() { return quantity; }
    public BigDecimal getSubtotal() { return subtotal; }
}