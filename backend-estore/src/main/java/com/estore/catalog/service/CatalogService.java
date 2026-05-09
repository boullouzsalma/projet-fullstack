package com.estore.catalog.service;
import com.estore.catalog.dto.*;
import com.estore.catalog.entity.*;
import com.estore.catalog.repository.*;
import com.estore.inventory.entity.Inventory;
import com.estore.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
@Service @RequiredArgsConstructor
public class CatalogService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    public List<CategoryResponse> getCategories() { return categoryRepository.findAll().stream().map(c -> new CategoryResponse(c.getId(), c.getName(), c.getDescription())).toList(); }
    public List<ProductResponse> getProducts(String keyword, Long categoryId) {
        boolean hasKeyword = keyword != null && !keyword.isBlank();
        boolean hasCategory = categoryId != null;
        List<Product> products;
        if (hasKeyword && hasCategory) products = productRepository.findByNameContainingIgnoreCaseAndCategoryId(keyword, categoryId);
        else if (hasKeyword) products = productRepository.findByNameContainingIgnoreCase(keyword);
        else if (hasCategory) products = productRepository.findByCategoryId(categoryId);
        else products = productRepository.findAll();
        return products.stream().map(this::toProductResponse).toList();
    }
    public ProductResponse getProduct(Long id) { return toProductResponse(findProduct(id)); }
    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId()).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        Product product = Product.builder().name(request.getName()).price(request.getPrice()).description(request.getDescription()).imageUrl(request.getImageUrl()).category(category).build();
        Inventory inv = Inventory.builder().quantity(request.getQuantity()).product(product).build();
        product.setInventory(inv);
        return toProductResponse(productRepository.save(product));
    }
    @Transactional
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = findProduct(id);
        Category category = categoryRepository.findById(request.getCategoryId()).orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        product.setName(request.getName()); product.setPrice(request.getPrice()); product.setDescription(request.getDescription()); product.setImageUrl(request.getImageUrl()); product.setCategory(category);
        if (product.getInventory() == null) product.setInventory(Inventory.builder().quantity(request.getQuantity()).product(product).build());
        else product.getInventory().setQuantity(request.getQuantity());
        return toProductResponse(productRepository.save(product));
    }
    @Transactional public void deleteProduct(Long id) { productRepository.delete(findProduct(id)); }
    public Product findProduct(Long id) { return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found")); }
    public ProductResponse toProductResponse(Product p) {
        return ProductResponse.builder().id(p.getId()).name(p.getName()).price(p.getPrice()).description(p.getDescription()).imageUrl(p.getImageUrl())
            .categoryId(p.getCategory()!=null?p.getCategory().getId():null).categoryName(p.getCategory()!=null?p.getCategory().getName():null)
            .stock(p.getInventory()!=null?p.getInventory().getQuantity():0).build();
    }
}
