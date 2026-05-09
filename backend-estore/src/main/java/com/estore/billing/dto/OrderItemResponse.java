package com.estore.billing.dto;
import lombok.Builder; import lombok.Getter;
@Getter @Builder
public class OrderItemResponse {
    private Long productId;
    private String productName;
    private String imageUrl;
    private Integer quantity;
    private Double unitPrice;
    private Double subtotal;
}
