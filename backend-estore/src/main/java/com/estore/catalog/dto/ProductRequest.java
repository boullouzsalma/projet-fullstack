package com.estore.catalog.dto;
import jakarta.validation.constraints.*;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class ProductRequest {
    @NotBlank private String name;
    @NotNull @Positive private Double price;
    private String description;
    private String imageUrl;
    @NotNull private Long categoryId;
    @NotNull @PositiveOrZero private Integer quantity;
}
