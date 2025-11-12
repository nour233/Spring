package com.example.cruddemo.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.example.cruddemo.entity.Product;
import com.example.cruddemo.repository.ProductRepository;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAll() { return productRepository.findAll(); }
    public Product getById(Long id) { return productRepository.findById(id).orElse(null); }
    public Product save(Product p) { return productRepository.save(p); }
    public void delete(Long id) { productRepository.deleteById(id); }
    public List<Product> searchByName(String keyword) { return productRepository.findByNameContaining(keyword); }
    public List<Product> searchByMinPrice(Double price) { return productRepository.findProductsByMinPrice(price); }
}
