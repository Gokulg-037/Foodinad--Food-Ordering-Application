package com.firstdemo.foodapp.repository;

import com.firstdemo.foodapp.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    List<Restaurant> findByLocation(String location);

    List<Restaurant> findByNameContainingIgnoreCase(String name);

    List<Restaurant> findByIsActiveTrue();
}