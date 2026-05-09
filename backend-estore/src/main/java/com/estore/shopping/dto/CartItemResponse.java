package com.estore.shopping.dto;
import lombok.Builder; import lombok.Getter;
@Getter @Builder
public class CartItemResponse {
    private Long id;
    private Long productId;
    private String productName;
    private String imageUrl;
    private Integer quantity;
    private Double unitPrice;
    private Double subtotal;
    private Integer availableStock;
}
