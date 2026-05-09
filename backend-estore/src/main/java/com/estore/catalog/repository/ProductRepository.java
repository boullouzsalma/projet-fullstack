package com.estore.catalog.repository;

import com.estore.catalog.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNameContainingIgnoreCase(String keyword);
    List<Product> findByCategoryId(Long categoryId);
    List<Product> findByNameContainingIgnoreCaseAndCategoryId(String keyword, Long categoryId);
    Optional<Product> findByNameIgnoreCase(String name);
}
