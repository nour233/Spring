package com.example.cruddemo.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.example.cruddemo.entity.Category;
import com.example.cruddemo.repository.CategoryRepository;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    public Category getById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    public Category save(Category c) {
        return categoryRepository.save(c);
    }

    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }

    public List<Category> searchByName(String name) {
        return categoryRepository.findByName(name);
    }

    public List<Category> searchByKeyword(String keyword) {
        return categoryRepository.searchByNameKeyword(keyword);
    }
}
