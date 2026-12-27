package com.firstdemo.foodapp.service;

import com.firstdemo.foodapp.dto.RestaurantResponseDTO;
import com.firstdemo.foodapp.entity.Restaurant;
import com.firstdemo.foodapp.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    private RestaurantResponseDTO convertToDTO(Restaurant restaurant) {
        return new RestaurantResponseDTO(
                restaurant.getId(),
                restaurant.getName(),
                restaurant.getDescription(),
                restaurant.getLocation(),
                restaurant.getRating(),
                restaurant.getImageUrl()
        );
    }

    public RestaurantResponseDTO addRestaurant(Restaurant restaurant) {
        return convertToDTO(restaurantRepository.save(restaurant));
    }

    public List<RestaurantResponseDTO> getAllRestaurants() {
        return restaurantRepository.findByIsActiveTrue()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public RestaurantResponseDTO getRestaurantById(Long id) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        return convertToDTO(restaurant);
    }

    public List<RestaurantResponseDTO> searchRestaurant(String name) {
        return restaurantRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<RestaurantResponseDTO> getRestaurantsByLocation(String location) {
        return restaurantRepository.findByLocation(location)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public RestaurantResponseDTO updateRestaurant(Long id, Restaurant updatedRestaurant) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        restaurant.setName(updatedRestaurant.getName());
        restaurant.setDescription(updatedRestaurant.getDescription());
        restaurant.setLocation(updatedRestaurant.getLocation());
        restaurant.setRating(updatedRestaurant.getRating());
        restaurant.setImageUrl(updatedRestaurant.getImageUrl());

        return convertToDTO(restaurantRepository.save(restaurant));
    }

    public void deleteRestaurant(Long id) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        restaurant.setIsActive(false);
        restaurantRepository.save(restaurant);
    }
}