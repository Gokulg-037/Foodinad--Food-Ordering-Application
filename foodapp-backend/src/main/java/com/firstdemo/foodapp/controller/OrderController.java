package com.firstdemo.foodapp.controller;

import com.firstdemo.foodapp.dto.OrderResponseDTO;
import com.firstdemo.foodapp.service.OrderService;
import com.firstdemo.foodapp.repository.UserRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final UserRepository userRepository;

    public OrderController(OrderService orderService,
                           UserRepository userRepository) {
        this.orderService = orderService;
        this.userRepository = userRepository;
    }

    private Long getAuthenticatedUserId(Authentication authentication) {
        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"))
                .getId();
    }

    @PostMapping("/place/{userId}")
    public ResponseEntity<OrderResponseDTO> placeOrder(
            @PathVariable Long userId,
            Authentication authentication) {

        verifyUser(userId, authentication);

        return ResponseEntity.ok(orderService.placeOrder(userId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponseDTO>> getOrderHistory(
            @PathVariable Long userId,
            Authentication authentication) {

        verifyUser(userId, authentication);

        return ResponseEntity.ok(orderService.getOrderHistory(userId));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponseDTO> getOrderById(
            @PathVariable Long orderId,
            Authentication authentication) {

        OrderResponseDTO order = orderService.getOrderById(orderId);

        Long authenticatedUserId = getAuthenticatedUserId(authentication);

        if (!authenticatedUserId.equals(order.getUserId())) {
            throw new AccessDeniedException(
                    "You cannot access another user's order");
        }

        return ResponseEntity.ok(order);
    }

    private void verifyUser(Long requestedUserId,
                            Authentication authentication) {

        Long authenticatedUserId = getAuthenticatedUserId(authentication);

        if (!authenticatedUserId.equals(requestedUserId)) {
            throw new AccessDeniedException(
                    "You cannot access another user's data");
        }
    }
    @GetMapping("/admin/all")
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @PutMapping("/admin/{orderId}/status")
    public ResponseEntity<OrderResponseDTO> updateOrderStatus(
            @PathVariable Long orderId,
            @RequestParam String status) {

        return ResponseEntity.ok(
                orderService.updateOrderStatus(orderId, status)
        );
    }
}