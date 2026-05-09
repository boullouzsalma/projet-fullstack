package com.estore.inventory.dto;
import jakarta.validation.constraints.*;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class StockUpdateRequest {
    @NotNull @PositiveOrZero private Integer quantity;
}
