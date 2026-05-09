package com.estore.shopping.dto;
import jakarta.validation.constraints.*;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class UpdateCartItemRequest {
    @NotNull private Long itemId;
    @NotNull @Positive private Integer quantity;
}
