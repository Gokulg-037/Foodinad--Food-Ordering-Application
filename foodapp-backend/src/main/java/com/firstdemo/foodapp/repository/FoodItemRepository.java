package com.firstdemo.foodapp.repository;

import com.firstdemo.foodapp.entity.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {

    List<FoodItem> findByRestaurantId(Long restaurantId);

    List<FoodItem> findByCategoryIgnoreCase(String category);

    List<FoodItem> findByNameContainingIgnoreCase(String name);

    List<FoodItem> findByIsAvailableTrue();
}