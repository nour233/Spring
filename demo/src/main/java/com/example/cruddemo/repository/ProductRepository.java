package com.example.cruddemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import com.example.cruddemo.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNameContaining(String keyword);

    @Query("SELECT p FROM Product p WHERE p.price > :minPrice")
    List<Product> findProductsByMinPrice(@Param("minPrice") Double minPrice);
}
