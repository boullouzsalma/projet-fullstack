package com.estore.shopping.dto;
import jakarta.validation.constraints.*;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class AddToCartRequest {
    @NotNull private Long userId;
    @NotNull private Long productId;
    @NotNull @Positive private Integer quantity;
}
