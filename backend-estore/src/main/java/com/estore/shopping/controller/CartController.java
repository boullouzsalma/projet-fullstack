package com.estore.shopping.controller;
import com.estore.shopping.dto.*;
import com.estore.shopping.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/cart") @RequiredArgsConstructor
public class CartController {
    private final CartService cartService;
    @GetMapping("/{userId}") public CartResponse getCart(@PathVariable Long userId) { return cartService.getCartByUser(userId); }
    @PostMapping("/add") public CartResponse addToCart(@Valid @RequestBody AddToCartRequest request) { return cartService.addToCart(request); }
    @PutMapping("/update") public CartResponse update(@Valid @RequestBody UpdateCartItemRequest request) { return cartService.updateQuantity(request); }
    @DeleteMapping("/remove/{itemId}") public CartResponse remove(@PathVariable Long itemId) { return cartService.removeItem(itemId); }
}
