package com.firstdemo.foodapp.controller;

import com.firstdemo.foodapp.dto.FoodItemResponseDTO;
import com.firstdemo.foodapp.entity.FoodItem;
import com.firstdemo.foodapp.service.FoodItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/food-items")
public class FoodItemController {

    private final FoodItemService foodItemService;

    public FoodItemController(FoodItemService foodItemService) {
        this.foodItemService = foodItemService;
    }

    @PostMapping("/restaurant/{restaurantId}")
    public ResponseEntity<FoodItemResponseDTO> addFoodItem(
            @PathVariable Long restaurantId,
            @RequestBody FoodItem foodItem) {
        return ResponseEntity.ok(foodItemService.addFoodItem(restaurantId, foodItem));
    }

    @GetMapping
    public ResponseEntity<List<FoodItemResponseDTO>> getAllFoodItems() {
        return ResponseEntity.ok(foodItemService.getAllFoodItems());
    }

    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<FoodItemResponseDTO>> getByRestaurant(
            @PathVariable Long restaurantId) {
        return ResponseEntity.ok(foodItemService.getFoodByRestaurant(restaurantId));
    }

    @GetMapping("/search")
    public ResponseEntity<List<FoodItemResponseDTO>> searchFood(
            @RequestParam String name) {
        return ResponseEntity.ok(foodItemService.searchFood(name));
    }

    @GetMapping("/category")
    public ResponseEntity<List<FoodItemResponseDTO>> getByCategory(
            @RequestParam String category) {
        return ResponseEntity.ok(foodItemService.getFoodByCategory(category));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FoodItemResponseDTO> updateFoodItem(
            @PathVariable Long id,
            @RequestBody FoodItem foodItem) {
        return ResponseEntity.ok(foodItemService.updateFoodItem(id, foodItem));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFoodItem(@PathVariable Long id) {
        foodItemService.deleteFoodItem(id);
        return ResponseEntity.noContent().build();
    }
}