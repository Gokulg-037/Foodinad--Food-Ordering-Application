package com.firstdemo.foodapp.dto;

import java.math.BigDecimal;

public class FoodItemResponseDTO {

    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String category;
    private String imageUrl;
    private Boolean isAvailable;
    private Long restaurantId;
    private String restaurantName;

    public FoodItemResponseDTO(Long id, String name, String description,
                               BigDecimal price, String category,
                               String imageUrl, Boolean isAvailable,
                               Long restaurantId, String restaurantName) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.imageUrl = imageUrl;
        this.isAvailable = isAvailable;
        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getPrice() { return price; }
    public String getCategory() { return category; }
    public String getImageUrl() { return imageUrl; }
    public Boolean getIsAvailable() { return isAvailable; }
    public Long getRestaurantId() { return restaurantId; }
    public String getRestaurantName() { return restaurantName; }
}