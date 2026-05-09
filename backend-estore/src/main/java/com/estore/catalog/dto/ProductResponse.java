package com.estore.catalog.dto;
import lombok.Builder; import lombok.Getter;
@Getter @Builder
public class ProductResponse {
    private Long id;
    private String name;
    private Double price;
    private String description;
    private String imageUrl;
    private Long categoryId;
    private String categoryName;
    private Integer stock;
}
