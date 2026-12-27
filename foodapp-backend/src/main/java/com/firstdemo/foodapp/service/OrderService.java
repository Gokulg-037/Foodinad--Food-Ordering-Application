package com.firstdemo.foodapp.service;

import com.firstdemo.foodapp.dto.OrderItemResponseDTO;
import com.firstdemo.foodapp.dto.OrderResponseDTO;
import com.firstdemo.foodapp.entity.*;
import com.firstdemo.foodapp.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;

    public OrderService(OrderRepository orderRepository,
                        CartRepository cartRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
    }

    private OrderResponseDTO convertToDTO(Orders order) {

        List<OrderItemResponseDTO> items = order.getItems().stream()
                .map(item -> {
                    BigDecimal subtotal = item.getPrice()
                            .multiply(BigDecimal.valueOf(item.getQuantity()));

                    return new OrderItemResponseDTO(
                            item.getId(),
                            item.getFoodItem().getId(),
                            item.getFoodItem().getName(),
                            item.getQuantity(),
                            item.getPrice(),
                            subtotal
                    );
                })
                .toList();

        return new OrderResponseDTO(
                order.getId(),
                order.getUser().getId(),
                order.getStatus(),
                order.getOrderDate(),
                order.getTotalAmount(),
                items
        );
    }

    @Transactional
    public OrderResponseDTO placeOrder(Long userId) {

        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        if (cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        Orders order = new Orders();

        order.setUser(cart.getUser());
        order.setStatus("PLACED");

        List<OrderItem> orderItems = new ArrayList<>();

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem cartItem : cart.getItems()) {

            OrderItem orderItem = new OrderItem();

            orderItem.setOrder(order);
            orderItem.setFoodItem(cartItem.getFoodItem());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getFoodItem().getPrice());

            orderItems.add(orderItem);

            BigDecimal itemTotal = cartItem.getFoodItem().getPrice()
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity()));

            total = total.add(itemTotal);
        }

        order.setItems(orderItems);
        order.setTotalAmount(total);

        Orders savedOrder = orderRepository.save(order);

        cart.getItems().clear();

        return convertToDTO(savedOrder);
    }

    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getOrderHistory(Long userId) {

        return orderRepository.findByUserId(userId)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public OrderResponseDTO getOrderById(Long orderId) {

        Orders order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return convertToDTO(order);
    }
    @Transactional(readOnly = true)
    public List<OrderResponseDTO> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    @Transactional
    public OrderResponseDTO updateOrderStatus(Long orderId, String status) {
        Orders order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        List<String> validStatuses = List.of(
                "PLACED", "PREPARING", "OUT_FOR_DELIVERY", "DELIVERED", "CANCELLED"
        );

        if (!validStatuses.contains(status)) {
            throw new IllegalArgumentException("Invalid order status");
        }

        order.setStatus(status);
        return convertToDTO(orderRepository.save(order));
    }
}