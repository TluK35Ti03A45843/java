package com.sale.backend.service;

import com.sale.backend.entity.Product;
import com.sale.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // Logic tìm kiếm
    public List<Product> searchProducts(String name, Double min, Double max) {
        return productRepository.findByNameContainingAndPriceBetween(name, min, max);
    }
}