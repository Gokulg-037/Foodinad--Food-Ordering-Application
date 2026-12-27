package com.firstdemo.foodapp.service;

import com.firstdemo.foodapp.dto.FoodItemResponseDTO;
import com.firstdemo.foodapp.entity.FoodItem;
import com.firstdemo.foodapp.entity.Restaurant;
import com.firstdemo.foodapp.repository.FoodItemRepository;
import com.firstdemo.foodapp.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodItemService {

    private final FoodItemRepository foodRepository;
    private final RestaurantRepository restaurantRepository;

    public FoodItemService(FoodItemRepository foodRepository,
                           RestaurantRepository restaurantRepository) {
        this.foodRepository = foodRepository;
        this.restaurantRepository = restaurantRepository;
    }

    private FoodItemResponseDTO convertToDTO(FoodItem food) {
        return new FoodItemResponseDTO(
                food.getId(),
                food.getName(),
                food.getDescription(),
                food.getPrice(),
                food.getCategory(),
                food.getImageUrl(),
                food.getIsAvailable(),
                food.getRestaurant().getId(),
                food.getRestaurant().getName()
        );
    }

    public FoodItemResponseDTO addFoodItem(Long restaurantId, FoodItem foodItem) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        foodItem.setRestaurant(restaurant);

        return convertToDTO(foodRepository.save(foodItem));
    }

    public List<FoodItemResponseDTO> getAllFoodItems() {
        return foodRepository.findByIsAvailableTrue()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<FoodItemResponseDTO> getFoodByRestaurant(Long restaurantId) {
        return foodRepository.findByRestaurantId(restaurantId)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<FoodItemResponseDTO> searchFood(String name) {
        return foodRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<FoodItemResponseDTO> getFoodByCategory(String category) {
        return foodRepository.findByCategoryIgnoreCase(category)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public FoodItemResponseDTO updateFoodItem(Long id, FoodItem updatedFood) {
        FoodItem food = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food item not found"));

        food.setName(updatedFood.getName());
        food.setDescription(updatedFood.getDescription());
        food.setPrice(updatedFood.getPrice());
        food.setCategory(updatedFood.getCategory());
        food.setImageUrl(updatedFood.getImageUrl());

        return convertToDTO(foodRepository.save(food));
    }

    public void deleteFoodItem(Long id) {
        FoodItem food = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food item not found"));

        food.setIsAvailable(false);
        foodRepository.save(food);
    }
}