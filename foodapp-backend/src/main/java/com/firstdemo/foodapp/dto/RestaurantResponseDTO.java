package com.firstdemo.foodapp.dto;

public class RestaurantResponseDTO {

    private Long id;
    private String name;
    private String description;
    private String location;
    private Double rating;
    private String imageUrl;

    public RestaurantResponseDTO(Long id, String name, String description,
                                 String location, Double rating, String imageUrl) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.location = location;
        this.rating = rating;
        this.imageUrl = imageUrl;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getLocation() { return location; }
    public Double getRating() { return rating; }
    public String getImageUrl() { return imageUrl; }
}