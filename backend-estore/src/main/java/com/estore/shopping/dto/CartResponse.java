package com.estore.shopping.dto;
import lombok.Builder; import lombok.Getter;
import java.util.List;
@Getter @Builder
public class CartResponse {
    private Long id;
    private Long userId;
    private List<CartItemResponse> items;
    private Double total;
}
