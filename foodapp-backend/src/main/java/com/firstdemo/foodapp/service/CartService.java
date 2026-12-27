package com.firstdemo.foodapp.service;

import com.firstdemo.foodapp.dto.CartItemResponseDTO;
import com.firstdemo.foodapp.dto.CartResponseDTO;
import com.firstdemo.foodapp.entity.*;
import com.firstdemo.foodapp.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final FoodItemRepository foodRepository;

    public CartService(CartRepository cartRepository,
                       CartItemRepository cartItemRepository,
                       UserRepository userRepository,
                       FoodItemRepository foodRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.userRepository = userRepository;
        this.foodRepository = foodRepository;
    }

    private CartResponseDTO convertToDTO(Cart cart) {

        List<CartItemResponseDTO> items = cart.getItems().stream()
                .map(item -> {
                    BigDecimal subtotal = item.getFoodItem().getPrice()
                            .multiply(BigDecimal.valueOf(item.getQuantity()));

                    return new CartItemResponseDTO(
                            item.getId(),
                            item.getFoodItem().getId(),
                            item.getFoodItem().getName(),
                            item.getFoodItem().getPrice(),
                            item.getQuantity(),
                            subtotal
                    );
                })
                .toList();

        return new CartResponseDTO(
                cart.getId(),
                cart.getUser().getId(),
                items,
                calculateTotal(cart)
        );
    }

    @Transactional
    public CartResponseDTO getCart(Long userId) {

        Cart cart = cartRepository.findByUserId(userId)
                .orElseGet(() -> createCart(userId));

        return convertToDTO(cart);
    }

    private Cart createCart(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = new Cart();
        cart.setUser(user);

        return cartRepository.save(cart);
    }

    @Transactional
    public CartResponseDTO addToCart(Long userId, Long foodId, Integer quantity) {

        if (quantity == null || quantity <= 0) {
            throw new RuntimeException("Quantity must be greater than zero");
        }

        Cart cart = cartRepository.findByUserId(userId)
                .orElseGet(() -> createCart(userId));

        FoodItem food = foodRepository.findById(foodId)
                .orElseThrow(() -> new RuntimeException("Food not found"));

        if (!Boolean.TRUE.equals(food.getIsAvailable())) {
            throw new RuntimeException("Food is unavailable");
        }

        if (cart.getItems().stream().anyMatch(
                item -> !item.getFoodItem().getRestaurant().getId()
                        .equals(food.getRestaurant().getId()))) {

            throw new RuntimeException(
                    "You can order from only one restaurant at a time");
        }

        CartItem item = cartItemRepository
                .findByCartIdAndFoodItemId(cart.getId(), foodId)
                .orElseGet(() -> {
                    CartItem newItem = new CartItem();
                    newItem.setCart(cart);
                    newItem.setFoodItem(food);
                    newItem.setQuantity(0);
                    return newItem;
                });

        item.setQuantity(item.getQuantity() + quantity);

        cartItemRepository.save(item);

        return convertToDTO(cartRepository.findById(cart.getId())
                .orElseThrow());
    }

    @Transactional
    public void removeFromCart(Long userId, Long itemId) {

        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        CartItem item = cart.getItems().stream()
                .filter(i -> i.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        cart.getItems().remove(item);
    }

    private BigDecimal calculateTotal(Cart cart) {

        return cart.getItems().stream()
                .map(item -> item.getFoodItem().getPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}