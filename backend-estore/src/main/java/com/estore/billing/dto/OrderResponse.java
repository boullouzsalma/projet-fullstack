package com.estore.billing.dto;
import lombok.Builder; import lombok.Getter;
import java.time.LocalDateTime; import java.util.List;
@Getter @Builder
public class OrderResponse {
    private Long id;
    private Long userId;
    private LocalDateTime orderDate;
    private Double totalAmount;
    private String status;
    private List<OrderItemResponse> items;
}
