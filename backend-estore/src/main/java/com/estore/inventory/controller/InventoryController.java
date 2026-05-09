package com.estore.inventory.controller;
import com.estore.inventory.dto.StockUpdateRequest;
import com.estore.inventory.entity.Inventory;
import com.estore.inventory.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/inventory") @RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;
    @GetMapping("/product/{productId}")
    public Inventory getByProduct(@PathVariable Long productId) { return inventoryService.getByProduct(productId); }
    @PutMapping("/product/{productId}")
    public Inventory updateStock(@PathVariable Long productId, @Valid @RequestBody StockUpdateRequest request) { return inventoryService.updateStock(productId, request); }
}
