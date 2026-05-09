package com.estore.catalog.controller;
import com.estore.catalog.dto.*;
import com.estore.catalog.service.CatalogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/admin/products") @RequiredArgsConstructor
public class AdminProductController {
    private final CatalogService catalogService;
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(@Valid @RequestBody ProductRequest request) { return catalogService.createProduct(request); }
    @PutMapping("/{id}")
    public ProductResponse updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequest request) { return catalogService.updateProduct(id, request); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id) { catalogService.deleteProduct(id); }
}
