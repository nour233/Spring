package com.example.cruddemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import com.example.cruddemo.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByName(String name);

    @Query("SELECT c FROM Category c WHERE c.name LIKE %:keyword%")
    List<Category> searchByNameKeyword(@Param("keyword") String keyword);
}
