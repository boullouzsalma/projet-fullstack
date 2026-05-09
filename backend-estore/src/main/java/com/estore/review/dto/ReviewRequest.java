package com.estore.review.dto;
import jakarta.validation.constraints.*;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class ReviewRequest {
    @NotNull private Long productId;
    @NotNull private Long userId;
    @NotBlank private String authorName;
    @NotNull @Min(1) @Max(5) private Integer rating;
    @NotBlank private String comment;
}
