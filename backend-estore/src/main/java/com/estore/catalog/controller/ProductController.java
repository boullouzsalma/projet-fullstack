package com.estore.catalog.controller;
import com.estore.catalog.dto.ProductResponse;
import com.estore.catalog.service.CatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/products") @RequiredArgsConstructor
public class ProductController {
    private final CatalogService catalogService;
    @GetMapping
    public List<ProductResponse> getProducts(@RequestParam(required=false) String keyword, @RequestParam(required=false) Long categoryId) {
        return catalogService.getProducts(keyword, categoryId);
    }
    @GetMapping("/{id}")
    public ProductResponse getProduct(@PathVariable Long id) { return catalogService.getProduct(id); }
}
