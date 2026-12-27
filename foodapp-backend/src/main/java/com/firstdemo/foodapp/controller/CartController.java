package com.firstdemo.foodapp.controller;

import com.firstdemo.foodapp.dto.CartResponseDTO;
import com.firstdemo.foodapp.service.CartService;
import com.firstdemo.foodapp.repository.UserRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;
    private final UserRepository userRepository;

    public CartController(CartService cartService,
                          UserRepository userRepository) {
        this.cartService = cartService;
        this.userRepository = userRepository;
    }

    private Long getAuthenticatedUserId(Authentication authentication) {
        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"))
                .getId();
    }

    private void verifyUser(Long requestedUserId, Authentication authentication) {
        Long authenticatedUserId = getAuthenticatedUserId(authentication);

        if (!authenticatedUserId.equals(requestedUserId)) {
            throw new AccessDeniedException("You cannot access another user's cart");
        }
    }

    @GetMapping("/{userId}")
    public ResponseEntity<CartResponseDTO> getCart(
            @PathVariable Long userId,
            Authentication authentication) {

        verifyUser(userId, authentication);

        return ResponseEntity.ok(cartService.getCart(userId));
    }

    @PostMapping("/{userId}/add/{foodId}")
    public ResponseEntity<CartResponseDTO> addToCart(
            @PathVariable Long userId,
            @PathVariable Long foodId,
            @RequestParam(defaultValue = "1") Integer quantity,
            Authentication authentication) {

        verifyUser(userId, authentication);

        return ResponseEntity.ok(
                cartService.addToCart(userId, foodId, quantity));
    }

    @DeleteMapping("/{userId}/remove/{itemId}")
    public ResponseEntity<Void> removeFromCart(
            @PathVariable Long userId,
            @PathVariable Long itemId,
            Authentication authentication) {

        verifyUser(userId, authentication);

        cartService.removeFromCart(userId, itemId);

        return ResponseEntity.noContent().build();
    }
}