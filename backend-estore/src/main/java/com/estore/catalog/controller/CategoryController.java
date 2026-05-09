package com.estore.catalog.controller;
import com.estore.catalog.dto.CategoryResponse;
import com.estore.catalog.service.CatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/categories") @RequiredArgsConstructor
public class CategoryController {
    private final CatalogService catalogService;
    @GetMapping public List<CategoryResponse> getCategories() { return catalogService.getCategories(); }
}
