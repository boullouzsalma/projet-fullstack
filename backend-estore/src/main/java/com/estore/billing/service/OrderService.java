package com.estore.billing.service;

import com.estore.billing.dto.OrderItemResponse;
import com.estore.billing.dto.OrderResponse;
import com.estore.billing.entity.CustomerOrder;
import com.estore.billing.entity.OrderItem;
import com.estore.billing.repository.OrderRepository;
import com.estore.catalog.entity.Product;
import com.estore.inventory.entity.Inventory;
import com.estore.inventory.repository.InventoryRepository;
import com.estore.shared.exception.BusinessException;
import com.estore.shared.exception.ResourceNotFoundException;
import com.estore.shopping.entity.Cart;
import com.estore.shopping.entity.CartItem;
import com.estore.shopping.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final InventoryRepository inventoryRepository;

    @Transactional
    public OrderResponse placeOrder(Long userId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        if (cart.getItems().isEmpty()) {
            throw new BusinessException("Cart is empty");
        }

        CustomerOrder order = CustomerOrder.builder()
                .user(cart.getUser())
                .orderDate(LocalDateTime.now())
                .status("CONFIRMED")
                .items(new ArrayList<>())
                .build();

        double total = 0.0;

        for (CartItem ci : new ArrayList<>(cart.getItems())) {
            Product p = ci.getProduct();

            Inventory inv = inventoryRepository.findByProductId(p.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Inventory not found"));

            if (ci.getQuantity() > inv.getQuantity()) {
                throw new BusinessException("Insufficient stock for " + p.getName());
            }

            inv.setQuantity(inv.getQuantity() - ci.getQuantity());
            inventoryRepository.save(inv);

            OrderItem oi = OrderItem.builder()
                    .order(order)
                    .product(p)
                    .quantity(ci.getQuantity())
                    .unitPrice(ci.getUnitPrice())
                    .build();

            order.getItems().add(oi);
            total += ci.getQuantity() * ci.getUnitPrice();
        }

        order.setTotalAmount(total);

        CustomerOrder saved = orderRepository.save(order);

        cart.getItems().clear();
        cartRepository.save(cart);

        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getOrdersByUser(Long userId) {
        return orderRepository.findByUserIdWithItems(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public OrderResponse getOrder(Long id) {
        CustomerOrder order = orderRepository.findByIdWithItems(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        return toResponse(order);
    }

    private OrderResponse toResponse(CustomerOrder order) {
        List<OrderItemResponse> items = order.getItems()
                .stream()
                .map(item -> {
                    Product p = item.getProduct();

                    return OrderItemResponse.builder()
                            .productId(p.getId())
                            .productName(p.getName())
                            .imageUrl(p.getImageUrl())
                            .quantity(item.getQuantity())
                            .unitPrice(item.getUnitPrice())
                            .subtotal(item.getQuantity() * item.getUnitPrice())
                            .build();
                })
                .toList();

        return OrderResponse.builder()
                .id(order.getId())
                .userId(order.getUser() != null ? order.getUser().getId() : null)
                .orderDate(order.getOrderDate())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .items(items)
                .build();
    }
}