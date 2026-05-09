package com.estore.shopping.service;
import com.estore.catalog.entity.Product;
import com.estore.catalog.repository.ProductRepository;
import com.estore.customer.entity.User;
import com.estore.customer.repository.UserRepository;
import com.estore.inventory.entity.Inventory;
import com.estore.inventory.repository.InventoryRepository;
import com.estore.shared.exception.*;
import com.estore.shopping.dto.*;
import com.estore.shopping.entity.*;
import com.estore.shopping.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.*;
@Service @RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;
    private final UserRepository userRepository;
    @Transactional public CartResponse getCartByUser(Long userId) { return toResponse(getOrCreateCart(userId)); }
    @Transactional
    public CartResponse addToCart(AddToCartRequest request) {
        Cart cart = getOrCreateCart(request.getUserId());
        Product product = productRepository.findById(request.getProductId()).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        Inventory inv = inventoryRepository.findByProductId(product.getId()).orElseThrow(() -> new ResourceNotFoundException("Inventory not found"));
        if (inv.getQuantity() < request.getQuantity()) throw new BusinessException("Insufficient stock");
        CartItem item = cartItemRepository.findByCartIdAndProductId(cart.getId(), product.getId()).orElse(null);
        if (item == null) {
            item = CartItem.builder().cart(cart).product(product).quantity(request.getQuantity()).unitPrice(product.getPrice()).build();
            cart.getItems().add(item);
        } else {
            int newQuantity = item.getQuantity() + request.getQuantity();
            if (newQuantity > inv.getQuantity()) throw new BusinessException("Insufficient stock");
            item.setQuantity(newQuantity);
        }
        cartRepository.save(cart);
        return toResponse(cart);
    }
    @Transactional
    public CartResponse updateQuantity(UpdateCartItemRequest request) {
        CartItem item = cartItemRepository.findById(request.getItemId()).orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));
        Inventory inv = inventoryRepository.findByProductId(item.getProduct().getId()).orElseThrow(() -> new ResourceNotFoundException("Inventory not found"));
        if (request.getQuantity() > inv.getQuantity()) throw new BusinessException("Insufficient stock");
        item.setQuantity(request.getQuantity());
        cartItemRepository.save(item);
        return toResponse(item.getCart());
    }
    @Transactional
    public CartResponse removeItem(Long itemId) {
        CartItem item = cartItemRepository.findById(itemId).orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));
        Cart cart = item.getCart();
        cart.getItems().remove(item);
        cartItemRepository.delete(item);
        return toResponse(cart);
    }
    public Cart getOrCreateCart(Long userId) {
        return cartRepository.findByUserId(userId).orElseGet(() -> {
            User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
            return cartRepository.save(Cart.builder().createdAt(LocalDateTime.now()).user(user).build());
        });
    }
    public CartResponse toResponse(Cart cart) {
        List<CartItemResponse> items = cart.getItems().stream().map(item -> {
            Product p = item.getProduct();
            Integer stock = p.getInventory()!=null ? p.getInventory().getQuantity() : 0;
            return CartItemResponse.builder().id(item.getId()).productId(p.getId()).productName(p.getName()).imageUrl(p.getImageUrl())
                .quantity(item.getQuantity()).unitPrice(item.getUnitPrice()).subtotal(item.getQuantity()*item.getUnitPrice()).availableStock(stock).build();
        }).toList();
        double total = items.stream().mapToDouble(CartItemResponse::getSubtotal).sum();
        return CartResponse.builder().id(cart.getId()).userId(cart.getUser()!=null?cart.getUser().getId():null).items(items).total(total).build();
    }
}
