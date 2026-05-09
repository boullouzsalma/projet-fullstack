package com.estore.billing.controller;
import com.estore.billing.dto.OrderResponse;
import com.estore.billing.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/orders") @RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse placeOrder(@RequestParam Long userId) { return orderService.placeOrder(userId); }
    @GetMapping("/{id}") public OrderResponse getOrder(@PathVariable Long id) { return orderService.getOrder(id); }
    @GetMapping("/user/{userId}") public List<OrderResponse> getOrdersByUser(@PathVariable Long userId) { return orderService.getOrdersByUser(userId); }
}
