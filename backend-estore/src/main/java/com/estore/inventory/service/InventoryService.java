package com.estore.inventory.service;
import com.estore.inventory.dto.StockUpdateRequest;
import com.estore.inventory.entity.Inventory;
import com.estore.inventory.repository.InventoryRepository;
import com.estore.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service @RequiredArgsConstructor
public class InventoryService {
    private final InventoryRepository inventoryRepository;
    public Inventory getByProduct(Long productId) { return inventoryRepository.findByProductId(productId).orElseThrow(() -> new ResourceNotFoundException("Inventory not found")); }
    @Transactional public Inventory updateStock(Long productId, StockUpdateRequest request) {
        Inventory inventory = getByProduct(productId); inventory.setQuantity(request.getQuantity()); return inventoryRepository.save(inventory);
    }
}
